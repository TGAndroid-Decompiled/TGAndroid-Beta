package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class r1a {
    public final v37 a;
    public final int b;
    public final s68 c;
    public c01 d;
    public c01 e;
    public c01 f;
    public long g;

    public r1a(v37 v37Var) {
        this.a = v37Var;
        synchronized (v37Var) {
            lg0 lg0Var = ((af3) v37Var.d).c;
        }
        this.b = 65536;
        this.c = new s68(32);
        c01 c01Var = new c01(0L, 65536);
        this.d = c01Var;
        this.e = c01Var;
        this.f = c01Var;
    }

    public static c01 d(c01 c01Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= c01Var.b) {
            c01Var = (c01) c01Var.d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (c01Var.b - j));
            hk hkVar = (hk) c01Var.c;
            byteBuffer.put(hkVar.a, ((int) (j - c01Var.a)) + hkVar.b, min);
            i -= min;
            j += min;
            if (j == c01Var.b) {
                c01Var = (c01) c01Var.d;
            }
        }
        return c01Var;
    }

    public static c01 e(c01 c01Var, long j, byte[] bArr, int i) {
        while (j >= c01Var.b) {
            c01Var = (c01) c01Var.d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (c01Var.b - j));
            hk hkVar = (hk) c01Var.c;
            System.arraycopy(hkVar.a, ((int) (j - c01Var.a)) + hkVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == c01Var.b) {
                c01Var = (c01) c01Var.d;
            }
        }
        return c01Var;
    }

    public static c01 f(c01 c01Var, nc3 nc3Var, gf1 gf1Var, s68 s68Var) {
        boolean z;
        if (nc3Var.getFlag(1073741824)) {
            long j = gf1Var.b;
            int i = 1;
            s68Var.K(1);
            c01 e = e(c01Var, j, s68Var.a, 1);
            long j2 = j + 1;
            byte b = s68Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            b73 b73Var = nc3Var.b;
            byte[] bArr = b73Var.a;
            if (bArr == null) {
                b73Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            c01Var = e(e, j2, b73Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                s68Var.K(2);
                c01Var = e(c01Var, j3, s68Var.a, 2);
                j3 += 2;
                i = s68Var.H();
            }
            int[] iArr = b73Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = b73Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                s68Var.K(i3);
                c01Var = e(c01Var, j3, s68Var.a, i3);
                j3 += i3;
                s68Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = s68Var.H();
                    iArr2[i4] = s68Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = gf1Var.a - ((int) (j3 - gf1Var.b));
            }
            ccc cccVar = (ccc) gf1Var.c;
            String str = nmc.a;
            byte[] bArr2 = cccVar.b;
            byte[] bArr3 = b73Var.a;
            byte b2 = cccVar.a;
            int i5 = cccVar.c;
            int i6 = cccVar.d;
            b73Var.f = i;
            b73Var.d = iArr;
            b73Var.e = iArr2;
            b73Var.b = bArr2;
            b73Var.a = bArr3;
            b73Var.c = b2;
            b73Var.g = i5;
            b73Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = b73Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                a73 a73Var = b73Var.j;
                a73Var.getClass();
                a73Var.a(i5, i6);
            }
            long j4 = gf1Var.b;
            int i7 = (int) (j3 - j4);
            gf1Var.b = j4 + i7;
            gf1Var.a -= i7;
        }
        if (nc3Var.hasSupplementalData()) {
            s68Var.K(4);
            c01 e2 = e(c01Var, gf1Var.b, s68Var.a, 4);
            int E = s68Var.E();
            gf1Var.b += 4;
            gf1Var.a -= 4;
            nc3Var.c(E);
            c01 d = d(e2, gf1Var.b, nc3Var.c, E);
            gf1Var.b += E;
            int i8 = gf1Var.a - E;
            gf1Var.a = i8;
            ByteBuffer byteBuffer = nc3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                nc3Var.f.clear();
            } else {
                nc3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, gf1Var.b, nc3Var.f, gf1Var.a);
        }
        nc3Var.c(gf1Var.a);
        return d(c01Var, gf1Var.b, nc3Var.c, gf1Var.a);
    }

    public final void a(c01 c01Var) {
        if (((hk) c01Var.c) == null) {
            return;
        }
        v37 v37Var = this.a;
        synchronized (v37Var) {
            ((af3) v37Var.d).c.z(c01Var);
            c01 c01Var2 = c01Var;
            while (c01Var2 != null) {
                hk hkVar = (hk) c01Var2.c;
                hkVar.getClass();
                v37Var.e0(hkVar);
                c01Var2 = (c01) c01Var2.d;
                if (c01Var2 == null || ((hk) c01Var2.c) == null) {
                    c01Var2 = null;
                }
            }
        }
        c01Var.c = null;
        c01Var.d = null;
    }

    public final void b(long j) {
        c01 c01Var;
        if (j != -1) {
            while (true) {
                c01Var = this.d;
                if (j < c01Var.b) {
                    break;
                }
                v37 v37Var = this.a;
                hk hkVar = (hk) c01Var.c;
                synchronized (v37Var) {
                    ((af3) v37Var.d).c.y(hkVar);
                    v37Var.e0(hkVar);
                }
                c01 c01Var2 = this.d;
                c01Var2.c = null;
                c01Var2.d = null;
                this.d = (c01) c01Var2.d;
            }
            if (this.e.a < c01Var.a) {
                this.e = c01Var;
            }
        }
    }

    public final int c(int i) {
        hk a;
        c01 c01Var = this.f;
        if (((hk) c01Var.c) == null) {
            v37 v37Var = this.a;
            synchronized (v37Var) {
                a = ((af3) v37Var.d).c.a();
                ((HashMap) v37Var.b).put(a, (cp8) v37Var.c);
                ze3 ze3Var = (ze3) ((af3) v37Var.d).o.get((cp8) v37Var.c);
                if (ze3Var != null) {
                    ze3Var.a();
                }
            }
            c01 c01Var2 = new c01(this.f.b, this.b);
            c01Var.c = a;
            c01Var.d = c01Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
