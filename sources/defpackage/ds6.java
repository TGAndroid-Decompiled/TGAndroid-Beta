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
public final class ds6 {
    public static final ks3 q = wr6.a();
    public static final AtomicLong r = new AtomicLong();
    public final int a;
    public final cs6 b;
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

    public ds6(int i, File file, TLRPC.Document document, cs6 cs6Var) {
        BitSet bitSet;
        this.a = i;
        this.g = document;
        this.b = cs6Var;
        long j = document.size;
        this.c = j;
        this.d = (int) ((32767 + j) / 32768);
        File file2 = new File(file, zt6.r(new StringBuilder(), document.id, ".bin"));
        this.e = file2;
        File file3 = new File(file, zt6.r(new StringBuilder(), document.id, ".mask32"));
        this.f = file3;
        if (file2.exists() && file2.length() == j && file3.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "r");
                byte[] bArr = new byte[(int) randomAccessFile.length()];
                randomAccessFile.readFully(bArr);
                bitSet = BitSet.valueOf(bArr);
                randomAccessFile.close();
            } catch (Exception e) {
                ug4.g(e, true);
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
                f3c f3cVar = (f3c) obj;
                this.p.put(Long.valueOf(f3cVar.offset), f3cVar.hash);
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
            bs6[] bs6VarArr = new bs6[(i2 - i) + 1];
            synchronized (this) {
                i3 = 0;
                for (int i5 = i; i5 <= i2; i5++) {
                    if (!this.i.get(i5)) {
                        bs6 bs6Var = (bs6) this.j.get(Integer.valueOf(i5));
                        if (bs6Var == null) {
                            bs6Var = new bs6(i5);
                            this.j.put(Integer.valueOf(i5), bs6Var);
                            if (this.k) {
                                l(bs6Var);
                            }
                            h(bs6Var);
                        }
                        bs6VarArr[i3] = bs6Var;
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
                    if (!bs6VarArr[i6].f.await(60L, TimeUnit.SECONDS)) {
                        str = "TIMEOUT";
                        synchronized (this) {
                            bs6 bs6Var2 = bs6VarArr[i6];
                            bs6Var2.e = false;
                            j(bs6Var2);
                        }
                    }
                    if (bs6VarArr[i6].g != null && str == null) {
                        str = bs6VarArr[i6].g;
                    }
                } catch (InterruptedException unused) {
                    ej6.n("interrupted");
                    return;
                }
            }
            if (str != null) {
                if (i4 + 1 < 4) {
                    if (rh4.r(str)) {
                        k(this.b.g(this.g));
                    } else if (!str.startsWith("FLOOD_WAIT_") && !str.startsWith("FLOOD_PREMIUM_WAIT_")) {
                        if (!"TIMEOUT".equals(str) && !str.startsWith("RETRY")) {
                            ej6.n(str);
                            return;
                        }
                    } else {
                        if (Utilities.A(str).intValue() <= 30) {
                            try {
                                Thread.sleep(Math.max(1, intValue) * 1000);
                            } catch (InterruptedException unused2) {
                                ej6.n("interrupted");
                                return;
                            }
                        } else {
                            ej6.n(str);
                            return;
                        }
                    }
                } else {
                    ej6.n(str);
                    return;
                }
            }
            i4++;
        }
    }

    public final void d(bs6 bs6Var, String str) {
        bs6Var.g = str;
        bs6Var.e = false;
        j(bs6Var);
        bs6Var.f.countDown();
    }

    public final void e(bs6 bs6Var, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error) {
        byte[] bArr;
        synchronized (this) {
            if (!bs6Var.e) {
                return;
            }
            if (tL_error != null) {
                if ((tLObject instanceof dee) && "FILE_TOKEN_INVALID".equals(tL_error.text)) {
                    this.k = false;
                    h(bs6Var);
                    return;
                }
                String str = tL_error.text;
                if (str == null) {
                    str = "ERROR_" + tL_error.code;
                }
                d(bs6Var, str);
                return;
            }
            if (tLObject2 instanceof kld) {
                kld kldVar = (kld) tLObject2;
                byte[] bArr2 = kldVar.encryption_key;
                if (bArr2 != null && bArr2.length == 32 && (bArr = kldVar.encryption_iv) != null && bArr.length == 16) {
                    this.k = true;
                    this.l = kldVar.dc_id;
                    this.m = kldVar.file_token;
                    this.n = bArr2;
                    this.o = bArr;
                    this.p.clear();
                    a(kldVar.file_hashes);
                    l(bs6Var);
                    h(bs6Var);
                } else {
                    d(bs6Var, "BAD_CDN_REDIRECT");
                }
            } else if (tLObject2 instanceof hld) {
                ?? tLMethod = new TLMethod();
                tLMethod.file_token = this.m;
                tLMethod.request_token = ((hld) tLObject2).request_token;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new j04(this, bs6Var, (byte) 25), null, null, 0, this.g.dc_id, 1, true);
            } else if (tLObject2 instanceof jld) {
                NativeByteBuffer nativeByteBuffer = ((jld) tLObject2).bytes;
                byte[] bArr3 = new byte[nativeByteBuffer.limit()];
                nativeByteBuffer.buffer.position(0);
                nativeByteBuffer.buffer.get(bArr3);
                q.postRunnable(new as6(this, bs6Var, bArr3, (byte) 1));
            } else if (tLObject2 instanceof gld) {
                NativeByteBuffer nativeByteBuffer2 = ((gld) tLObject2).bytes;
                byte[] bArr4 = new byte[nativeByteBuffer2.limit()];
                nativeByteBuffer2.buffer.position(0);
                nativeByteBuffer2.buffer.get(bArr4);
                q.postRunnable(new as6(this, bs6Var, bArr4, (byte) 2));
            } else {
                d(bs6Var, "UNEXPECTED_RESPONSE");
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

    public final void h(bs6 bs6Var) {
        byte[] bArr;
        long j = bs6Var.c;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a);
        if (this.k) {
            ?? tLMethod = new TLMethod();
            tLMethod.file_token = this.m;
            tLMethod.offset = j;
            tLMethod.limit = bs6Var.d;
            connectionsManager.sendRequest(tLMethod, new oe5(this, bs6Var, tLMethod, (byte) 11), null, null, 1, this.l, 2, true);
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
        tLMethod2.limit = bs6Var.d;
        tLMethod2.cdn_supported = true;
        connectionsManager.sendRequest(tLMethod2, new oe5(this, bs6Var, tLMethod2, (byte) 12), null, null, 0, this.g.dc_id, 2, true);
    }

    public final void i(bs6 bs6Var, byte[] bArr, boolean z) {
        byte[] bArr2;
        long j = bs6Var.c;
        int min = (int) Math.min(bs6Var.d, this.c - j);
        if (bArr.length != min) {
            d(bs6Var, "SHORT_BLOCK_" + bArr.length + "_" + min);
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
                long j3 = bs6Var.c;
                ?? tLMethod = new TLMethod();
                tLMethod.file_token = this.m;
                tLMethod.offset = j3;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new wu0(this, j3, bs6Var, bArr, (byte) 3), null, null, 0, this.g.dc_id, 1, true);
                return;
            }
            try {
                bArr2 = MessageDigest.getInstance("SHA-256").digest(bArr);
            } catch (Exception unused) {
                bArr2 = new byte[0];
            }
            if (!Arrays.equals(bArr3, bArr2)) {
                ug4.d("map: cdn hash mismatch doc=" + this.g.id + " offset=" + j);
                this.k = false;
                d(bs6Var, "RETRY_CDN_HASH");
                return;
            }
        }
        m(bs6Var, bArr);
    }

    public final void j(bs6 bs6Var) {
        for (int i = bs6Var.a; i <= bs6Var.b; i++) {
            Integer valueOf = Integer.valueOf(i);
            HashMap hashMap = this.j;
            if (hashMap.get(valueOf) == bs6Var) {
                hashMap.remove(Integer.valueOf(i));
            }
        }
    }

    public final void k(TLRPC.Document document) {
        if (document != null && document.id == this.g.id) {
            this.g = document;
        }
    }

    public final void l(bs6 bs6Var) {
        int i = (bs6Var.a / 4) << 2;
        int min = Math.min(this.d - 1, i + 3);
        bs6Var.a = i;
        bs6Var.b = min;
        bs6Var.c = i << 15;
        bs6Var.d = 131072;
        while (i <= min) {
            if (!this.i.get(i)) {
                Integer valueOf = Integer.valueOf(i);
                HashMap hashMap = this.j;
                if (!hashMap.containsKey(valueOf)) {
                    hashMap.put(Integer.valueOf(i), bs6Var);
                }
            }
            i++;
        }
    }

    public final void m(bs6 bs6Var, byte[] bArr) {
        BitSet bitSet = this.i;
        try {
            RandomAccessFile f = f();
            f.seek(bs6Var.c);
            f.write(bArr);
            bitSet.set(bs6Var.a, bs6Var.b + 1);
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.f, "rw");
            byte[] byteArray = bitSet.toByteArray();
            randomAccessFile.setLength(0L);
            randomAccessFile.write(byteArray);
            randomAccessFile.close();
            r.addAndGet(bArr.length);
            d(bs6Var, null);
        } catch (IOException e) {
            ug4.g(e, true);
            d(bs6Var, "IO");
        }
    }
}
