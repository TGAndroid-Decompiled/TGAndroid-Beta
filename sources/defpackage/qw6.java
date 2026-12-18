package defpackage;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qw6 {
    public static final ju3 q = jw6.a();
    public static final AtomicLong r = new AtomicLong();
    public final int a;
    public final pw6 b;
    public final long c;
    public final int d;
    public final File e;
    public final File f;
    public volatile TLRPC.Document g;
    public RandomAccessFile h;
    public final BitSet i;
    public boolean k;
    public int l;
    public byte[] m;
    public byte[] n;
    public byte[] o;
    public final HashMap j = new HashMap();
    public final HashMap p = new HashMap();

    public qw6(int i, File file, TLRPC.Document document, pw6 pw6Var) {
        BitSet bitSet;
        this.a = i;
        this.g = document;
        this.b = pw6Var;
        long j = document.size;
        this.c = j;
        this.d = (int) ((32767 + j) / 32768);
        File file2 = new File(file, ny6.p(new StringBuilder(), document.id, ".bin"));
        this.e = file2;
        File file3 = new File(file, ny6.p(new StringBuilder(), document.id, ".mask32"));
        this.f = file3;
        if (file2.exists() && file2.length() == j && file3.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "r");
                byte[] bArr = new byte[(int) randomAccessFile.length()];
                randomAccessFile.readFully(bArr);
                bitSet = BitSet.valueOf(bArr);
                randomAccessFile.close();
            } catch (Exception e) {
                pj4.g(e, true);
            }
            this.i = bitSet;
        }
        bitSet = new BitSet(this.d);
        this.i = bitSet;
    }

    public final void a(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) obj;
                this.p.put(Long.valueOf(tL_fileHash.offset), tL_fileHash.hash);
            }
        }
    }

    public final synchronized void b() {
        RandomAccessFile randomAccessFile = this.h;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException unused) {
            }
            this.h = null;
        }
    }

    public final void c(int i, int i2) {
        int i3;
        int intValue;
        int i4 = 0;
        while (true) {
            ow6[] ow6VarArr = new ow6[(i2 - i) + 1];
            synchronized (this) {
                i3 = 0;
                for (int i5 = i; i5 <= i2; i5++) {
                    if (!this.i.get(i5)) {
                        ow6 ow6Var = (ow6) this.j.get(Integer.valueOf(i5));
                        if (ow6Var == null) {
                            ow6Var = new ow6(i5);
                            this.j.put(Integer.valueOf(i5), ow6Var);
                            if (this.k) {
                                l(ow6Var);
                            }
                            h(ow6Var);
                        }
                        ow6VarArr[i3] = ow6Var;
                        i3++;
                    }
                }
            }
            if (i3 == 0) {
                return;
            }
            String str = null;
            for (int i6 = 0; i6 < i3; i6++) {
                try {
                    if (!ow6VarArr[i6].f.await(60L, TimeUnit.SECONDS)) {
                        str = "TIMEOUT";
                        synchronized (this) {
                            ow6 ow6Var2 = ow6VarArr[i6];
                            ow6Var2.e = false;
                            j(ow6Var2);
                        }
                    }
                    if (ow6VarArr[i6].g != null && str == null) {
                        str = ow6VarArr[i6].g;
                    }
                } catch (InterruptedException unused) {
                    nn6.o("interrupted");
                    return;
                }
            }
            if (str != null) {
                if (i4 + 1 < 4) {
                    if (mk4.r(str)) {
                        k(this.b.e(this.g));
                    } else if (!str.startsWith("FLOOD_WAIT_") && !str.startsWith("FLOOD_PREMIUM_WAIT_")) {
                        if (!"TIMEOUT".equals(str) && !str.startsWith("RETRY")) {
                            nn6.o(str);
                            return;
                        }
                    } else {
                        if (Utilities.z(str).intValue() <= 30) {
                            try {
                                Thread.sleep(Math.max(1, intValue) * 1000);
                            } catch (InterruptedException unused2) {
                                nn6.o("interrupted");
                                return;
                            }
                        } else {
                            nn6.o(str);
                            return;
                        }
                    }
                } else {
                    nn6.o(str);
                    return;
                }
            }
            i4++;
        }
    }

    public final void d(ow6 ow6Var, String str) {
        ow6Var.g = str;
        ow6Var.e = false;
        j(ow6Var);
        ow6Var.f.countDown();
    }

    public final void e(ow6 ow6Var, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error) {
        byte[] bArr;
        synchronized (this) {
            if (!ow6Var.e) {
                return;
            }
            if (tL_error != null) {
                if ((tLObject instanceof TLRPC.TL_upload_getCdnFile) && "FILE_TOKEN_INVALID".equals(tL_error.text)) {
                    this.k = false;
                    h(ow6Var);
                    return;
                }
                String str = tL_error.text;
                if (str == null) {
                    str = "ERROR_" + tL_error.code;
                }
                d(ow6Var, str);
                return;
            }
            if (tLObject2 instanceof TLRPC.TL_upload_fileCdnRedirect) {
                TLRPC.TL_upload_fileCdnRedirect tL_upload_fileCdnRedirect = (TLRPC.TL_upload_fileCdnRedirect) tLObject2;
                byte[] bArr2 = tL_upload_fileCdnRedirect.encryption_key;
                if (bArr2 != null && bArr2.length == 32 && (bArr = tL_upload_fileCdnRedirect.encryption_iv) != null && bArr.length == 16) {
                    this.k = true;
                    this.l = tL_upload_fileCdnRedirect.dc_id;
                    this.m = tL_upload_fileCdnRedirect.file_token;
                    this.n = bArr2;
                    this.o = bArr;
                    this.p.clear();
                    a(tL_upload_fileCdnRedirect.file_hashes);
                    l(ow6Var);
                    h(ow6Var);
                } else {
                    d(ow6Var, "BAD_CDN_REDIRECT");
                }
            } else if (tLObject2 instanceof TLRPC.TL_upload_cdnFileReuploadNeeded) {
                TLRPC.TL_upload_reuploadCdnFile tL_upload_reuploadCdnFile = new TLRPC.TL_upload_reuploadCdnFile();
                tL_upload_reuploadCdnFile.file_token = this.m;
                tL_upload_reuploadCdnFile.request_token = ((TLRPC.TL_upload_cdnFileReuploadNeeded) tLObject2).request_token;
                ConnectionsManager.getInstance(this.a).sendRequest(tL_upload_reuploadCdnFile, new i24(this, ow6Var, (byte) 24), null, null, 0, this.g.dc_id, 1, true);
            } else if (tLObject2 instanceof TLRPC.TL_upload_file) {
                NativeByteBuffer nativeByteBuffer = ((TLRPC.TL_upload_file) tLObject2).bytes;
                byte[] bArr3 = new byte[nativeByteBuffer.limit()];
                nativeByteBuffer.buffer.position(0);
                nativeByteBuffer.buffer.get(bArr3);
                q.postRunnable(new nw6(this, ow6Var, bArr3, (byte) 1));
            } else if (tLObject2 instanceof TLRPC.TL_upload_cdnFile) {
                NativeByteBuffer nativeByteBuffer2 = ((TLRPC.TL_upload_cdnFile) tLObject2).bytes;
                byte[] bArr4 = new byte[nativeByteBuffer2.limit()];
                nativeByteBuffer2.buffer.position(0);
                nativeByteBuffer2.buffer.get(bArr4);
                q.postRunnable(new nw6(this, ow6Var, bArr4, (byte) 2));
            } else {
                d(ow6Var, "UNEXPECTED_RESPONSE");
            }
        }
    }

    public final RandomAccessFile f() {
        if (this.h == null) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.e, "rw");
            this.h = randomAccessFile;
            long length = randomAccessFile.length();
            long j = this.c;
            if (length != j) {
                this.h.setLength(j);
            }
        }
        return this.h;
    }

    public final byte[] g(int i, long j) {
        if (j >= 0 && i >= 0) {
            long j2 = i + j;
            if (j2 <= this.c) {
                byte[] bArr = new byte[i];
                if (i == 0) {
                    return bArr;
                }
                c((int) (j / 32768), (int) ((j2 - 1) / 32768));
                synchronized (this) {
                    RandomAccessFile f = f();
                    f.seek(j);
                    f.readFully(bArr);
                }
                return bArr;
            }
        }
        long j3 = this.c;
        throw new IOException("range " + j + "+" + i + " out of " + j3);
    }

    public final void h(ow6 ow6Var) {
        byte[] bArr;
        long j = ow6Var.c;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a);
        if (this.k) {
            TLRPC.TL_upload_getCdnFile tL_upload_getCdnFile = new TLRPC.TL_upload_getCdnFile();
            tL_upload_getCdnFile.file_token = this.m;
            tL_upload_getCdnFile.offset = j;
            tL_upload_getCdnFile.limit = ow6Var.d;
            connectionsManager.sendRequest(tL_upload_getCdnFile, new sh5(this, ow6Var, tL_upload_getCdnFile, (byte) 11), null, null, 1, this.l, 2, true);
            return;
        }
        TLRPC.TL_inputDocumentFileLocation tL_inputDocumentFileLocation = new TLRPC.TL_inputDocumentFileLocation();
        tL_inputDocumentFileLocation.id = this.g.id;
        tL_inputDocumentFileLocation.access_hash = this.g.access_hash;
        if (this.g.file_reference != null) {
            bArr = this.g.file_reference;
        } else {
            bArr = new byte[0];
        }
        tL_inputDocumentFileLocation.file_reference = bArr;
        tL_inputDocumentFileLocation.thumb_size = "";
        TLRPC.TL_upload_getFile tL_upload_getFile = new TLRPC.TL_upload_getFile();
        tL_upload_getFile.location = tL_inputDocumentFileLocation;
        tL_upload_getFile.offset = j;
        tL_upload_getFile.limit = ow6Var.d;
        tL_upload_getFile.cdn_supported = true;
        connectionsManager.sendRequest(tL_upload_getFile, new sh5(this, ow6Var, tL_upload_getFile, (byte) 12), null, null, 0, this.g.dc_id, 2, true);
    }

    public final void i(ow6 ow6Var, byte[] bArr, boolean z) {
        byte[] bArr2;
        long j = ow6Var.c;
        int min = (int) Math.min(ow6Var.d, this.c - j);
        if (bArr.length != min) {
            d(ow6Var, "SHORT_BLOCK_" + bArr.length + "_" + min);
            return;
        }
        if (z) {
            byte[] copyOf = Arrays.copyOf(this.o, 16);
            long j2 = j / 16;
            copyOf[15] = (byte) j2;
            copyOf[14] = (byte) (j2 >> 8);
            copyOf[13] = (byte) (j2 >> 16);
            copyOf[12] = (byte) (j2 >> 24);
            Utilities.aesCtrDecryptionByteArray(bArr, this.n, copyOf, 0, bArr.length, 0);
            byte[] bArr3 = (byte[]) this.p.get(Long.valueOf(j));
            if (bArr3 == null) {
                long j3 = ow6Var.c;
                TLRPC.TL_upload_getCdnFileHashes tL_upload_getCdnFileHashes = new TLRPC.TL_upload_getCdnFileHashes();
                tL_upload_getCdnFileHashes.file_token = this.m;
                tL_upload_getCdnFileHashes.offset = j3;
                ConnectionsManager.getInstance(this.a).sendRequest(tL_upload_getCdnFileHashes, new cv0(this, j3, ow6Var, bArr, (byte) 3), null, null, 0, this.g.dc_id, 1, true);
                return;
            }
            try {
                bArr2 = MessageDigest.getInstance("SHA-256").digest(bArr);
            } catch (Exception unused) {
                bArr2 = new byte[0];
            }
            if (!Arrays.equals(bArr3, bArr2)) {
                pj4.d("map: cdn hash mismatch doc=" + this.g.id + " offset=" + j);
                this.k = false;
                d(ow6Var, "RETRY_CDN_HASH");
                return;
            }
        }
        m(ow6Var, bArr);
    }

    public final void j(ow6 ow6Var) {
        for (int i = ow6Var.a; i <= ow6Var.b; i++) {
            Integer valueOf = Integer.valueOf(i);
            HashMap hashMap = this.j;
            if (hashMap.get(valueOf) == ow6Var) {
                hashMap.remove(Integer.valueOf(i));
            }
        }
    }

    public final void k(TLRPC.Document document) {
        if (document != null && document.id == this.g.id) {
            this.g = document;
        }
    }

    public final void l(ow6 ow6Var) {
        int i = (ow6Var.a / 4) << 2;
        int min = Math.min(this.d - 1, i + 3);
        ow6Var.a = i;
        ow6Var.b = min;
        ow6Var.c = i << 15;
        ow6Var.d = 131072;
        while (i <= min) {
            if (!this.i.get(i)) {
                Integer valueOf = Integer.valueOf(i);
                HashMap hashMap = this.j;
                if (!hashMap.containsKey(valueOf)) {
                    hashMap.put(Integer.valueOf(i), ow6Var);
                }
            }
            i++;
        }
    }

    public final void m(ow6 ow6Var, byte[] bArr) {
        BitSet bitSet = this.i;
        try {
            RandomAccessFile f = f();
            f.seek(ow6Var.c);
            f.write(bArr);
            bitSet.set(ow6Var.a, ow6Var.b + 1);
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.f, "rw");
            byte[] byteArray = bitSet.toByteArray();
            randomAccessFile.setLength(0L);
            randomAccessFile.write(byteArray);
            randomAccessFile.close();
            r.addAndGet(bArr.length);
            d(ow6Var, null);
        } catch (IOException e) {
            pj4.g(e, true);
            d(ow6Var, "IO");
        }
    }
}
