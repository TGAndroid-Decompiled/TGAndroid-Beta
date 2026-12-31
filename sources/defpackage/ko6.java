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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ko6 {
    public static final uq3 q = do6.a();
    public static final AtomicLong r = new AtomicLong();
    public final int a;
    public final jo6 b;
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

    public ko6(int i, File file, TLRPC.Document document, jo6 jo6Var) {
        BitSet bitSet;
        this.a = i;
        this.g = document;
        this.b = jo6Var;
        long j = document.size;
        this.c = j;
        this.d = (int) ((32767 + j) / 32768);
        File file2 = new File(file, zo6.r(new StringBuilder(), document.id, ".bin"));
        this.e = file2;
        File file3 = new File(file, zo6.r(new StringBuilder(), document.id, ".mask32"));
        this.f = file3;
        if (file2.exists() && file2.length() == j && file3.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "r");
                byte[] bArr = new byte[(int) randomAccessFile.length()];
                randomAccessFile.readFully(bArr);
                bitSet = BitSet.valueOf(bArr);
                randomAccessFile.close();
            } catch (Exception e) {
                qe4.g(e, true);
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
                cyb cybVar = (cyb) obj;
                this.p.put(Long.valueOf(cybVar.offset), cybVar.hash);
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
            io6[] io6VarArr = new io6[(i2 - i) + 1];
            synchronized (this) {
                i3 = 0;
                for (int i5 = i; i5 <= i2; i5++) {
                    if (!this.i.get(i5)) {
                        io6 io6Var = (io6) this.j.get(Integer.valueOf(i5));
                        if (io6Var == null) {
                            io6Var = new io6(i5);
                            this.j.put(Integer.valueOf(i5), io6Var);
                            if (this.k) {
                                l(io6Var);
                            }
                            h(io6Var);
                        }
                        io6VarArr[i3] = io6Var;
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
                    if (!io6VarArr[i6].f.await(60L, TimeUnit.SECONDS)) {
                        str = "TIMEOUT";
                        synchronized (this) {
                            io6 io6Var2 = io6VarArr[i6];
                            io6Var2.e = false;
                            j(io6Var2);
                        }
                    }
                    if (io6VarArr[i6].g != null && str == null) {
                        str = io6VarArr[i6].g;
                    }
                } catch (InterruptedException unused) {
                    qf6.o("interrupted");
                    return;
                }
            }
            if (str != null) {
                if (i4 + 1 < 4) {
                    if (nf4.r(str)) {
                        k(this.b.d(this.g));
                    } else if (!str.startsWith("FLOOD_WAIT_") && !str.startsWith("FLOOD_PREMIUM_WAIT_")) {
                        if (!"TIMEOUT".equals(str) && !str.startsWith("RETRY")) {
                            qf6.o(str);
                            return;
                        }
                    } else {
                        if (Utilities.A(str).intValue() <= 30) {
                            try {
                                Thread.sleep(Math.max(1, intValue) * 1000);
                            } catch (InterruptedException unused2) {
                                qf6.o("interrupted");
                                return;
                            }
                        } else {
                            qf6.o(str);
                            return;
                        }
                    }
                } else {
                    qf6.o(str);
                    return;
                }
            }
            i4++;
        }
    }

    public final void d(io6 io6Var, String str) {
        io6Var.g = str;
        io6Var.e = false;
        j(io6Var);
        io6Var.f.countDown();
    }

    public final void e(io6 io6Var, TLObject tLObject, TLObject tLObject2, jxb jxbVar) {
        byte[] bArr;
        synchronized (this) {
            if (!io6Var.e) {
                return;
            }
            if (jxbVar != null) {
                if ((tLObject instanceof ene) && "FILE_TOKEN_INVALID".equals(jxbVar.text)) {
                    this.k = false;
                    h(io6Var);
                    return;
                }
                String str = jxbVar.text;
                if (str == null) {
                    str = "ERROR_" + jxbVar.code;
                }
                d(io6Var, str);
                return;
            }
            if (tLObject2 instanceof fud) {
                fud fudVar = (fud) tLObject2;
                byte[] bArr2 = fudVar.encryption_key;
                if (bArr2 != null && bArr2.length == 32 && (bArr = fudVar.encryption_iv) != null && bArr.length == 16) {
                    this.k = true;
                    this.l = fudVar.dc_id;
                    this.m = fudVar.file_token;
                    this.n = bArr2;
                    this.o = bArr;
                    this.p.clear();
                    a(fudVar.file_hashes);
                    l(io6Var);
                    h(io6Var);
                } else {
                    d(io6Var, "BAD_CDN_REDIRECT");
                }
            } else if (tLObject2 instanceof cud) {
                ?? tLMethod = new TLMethod();
                tLMethod.file_token = this.m;
                tLMethod.request_token = ((cud) tLObject2).request_token;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new sy3(this, io6Var, (byte) 25), null, null, 0, this.g.dc_id, 1, true);
            } else if (tLObject2 instanceof eud) {
                NativeByteBuffer nativeByteBuffer = ((eud) tLObject2).bytes;
                byte[] bArr3 = new byte[nativeByteBuffer.limit()];
                nativeByteBuffer.buffer.position(0);
                nativeByteBuffer.buffer.get(bArr3);
                q.postRunnable(new ho6(this, io6Var, bArr3, (byte) 1));
            } else if (tLObject2 instanceof bud) {
                NativeByteBuffer nativeByteBuffer2 = ((bud) tLObject2).bytes;
                byte[] bArr4 = new byte[nativeByteBuffer2.limit()];
                nativeByteBuffer2.buffer.position(0);
                nativeByteBuffer2.buffer.get(bArr4);
                q.postRunnable(new ho6(this, io6Var, bArr4, (byte) 2));
            } else {
                d(io6Var, "UNEXPECTED_RESPONSE");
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

    public final void h(io6 io6Var) {
        byte[] bArr;
        long j = io6Var.c;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a);
        if (this.k) {
            ?? tLMethod = new TLMethod();
            tLMethod.file_token = this.m;
            tLMethod.offset = j;
            tLMethod.limit = io6Var.d;
            connectionsManager.sendRequest(tLMethod, new ub5(this, io6Var, tLMethod, (byte) 11), null, null, 1, this.l, 2, true);
            return;
        }
        ?? tLObject = new TLObject();
        tLObject.id = this.g.id;
        tLObject.access_hash = this.g.access_hash;
        if (this.g.file_reference != null) {
            bArr = this.g.file_reference;
        } else {
            bArr = new byte[0];
        }
        tLObject.file_reference = bArr;
        tLObject.thumb_size = "";
        ?? tLMethod2 = new TLMethod();
        tLMethod2.location = tLObject;
        tLMethod2.offset = j;
        tLMethod2.limit = io6Var.d;
        tLMethod2.cdn_supported = true;
        connectionsManager.sendRequest(tLMethod2, new ub5(this, io6Var, tLMethod2, (byte) 12), null, null, 0, this.g.dc_id, 2, true);
    }

    public final void i(io6 io6Var, byte[] bArr, boolean z) {
        byte[] bArr2;
        long j = io6Var.c;
        int min = (int) Math.min(io6Var.d, this.c - j);
        if (bArr.length != min) {
            d(io6Var, "SHORT_BLOCK_" + bArr.length + "_" + min);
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
                long j3 = io6Var.c;
                ?? tLMethod = new TLMethod();
                tLMethod.file_token = this.m;
                tLMethod.offset = j3;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new lu0(this, j3, io6Var, bArr, (byte) 3), null, null, 0, this.g.dc_id, 1, true);
                return;
            }
            try {
                bArr2 = MessageDigest.getInstance("SHA-256").digest(bArr);
            } catch (Exception unused) {
                bArr2 = new byte[0];
            }
            if (!Arrays.equals(bArr3, bArr2)) {
                qe4.d("map: cdn hash mismatch doc=" + this.g.id + " offset=" + j);
                this.k = false;
                d(io6Var, "RETRY_CDN_HASH");
                return;
            }
        }
        m(io6Var, bArr);
    }

    public final void j(io6 io6Var) {
        for (int i = io6Var.a; i <= io6Var.b; i++) {
            Integer valueOf = Integer.valueOf(i);
            HashMap hashMap = this.j;
            if (hashMap.get(valueOf) == io6Var) {
                hashMap.remove(Integer.valueOf(i));
            }
        }
    }

    public final void k(TLRPC.Document document) {
        if (document != null && document.id == this.g.id) {
            this.g = document;
        }
    }

    public final void l(io6 io6Var) {
        int i = (io6Var.a / 4) << 2;
        int min = Math.min(this.d - 1, i + 3);
        io6Var.a = i;
        io6Var.b = min;
        io6Var.c = i << 15;
        io6Var.d = 131072;
        while (i <= min) {
            if (!this.i.get(i)) {
                Integer valueOf = Integer.valueOf(i);
                HashMap hashMap = this.j;
                if (!hashMap.containsKey(valueOf)) {
                    hashMap.put(Integer.valueOf(i), io6Var);
                }
            }
            i++;
        }
    }

    public final void m(io6 io6Var, byte[] bArr) {
        BitSet bitSet = this.i;
        try {
            RandomAccessFile f = f();
            f.seek(io6Var.c);
            f.write(bArr);
            bitSet.set(io6Var.a, io6Var.b + 1);
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.f, "rw");
            byte[] byteArray = bitSet.toByteArray();
            randomAccessFile.setLength(0L);
            randomAccessFile.write(byteArray);
            randomAccessFile.close();
            r.addAndGet(bArr.length);
            d(io6Var, null);
        } catch (IOException e) {
            qe4.g(e, true);
            d(io6Var, "IO");
        }
    }
}
