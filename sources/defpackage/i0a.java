package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class i0a {
    public final x27 a;
    public final int b;
    public final o58 c;
    public c01 d;
    public c01 e;
    public c01 f;
    public long g;

    public i0a(x27 x27Var) {
        this.a = x27Var;
        synchronized (x27Var) {
            kg0 kg0Var = ((me3) x27Var.d).c;
        }
        this.b = 65536;
        this.c = new o58(32);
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
            gk gkVar = (gk) c01Var.c;
            byteBuffer.put(gkVar.a, ((int) (j - c01Var.a)) + gkVar.b, min);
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
            gk gkVar = (gk) c01Var.c;
            System.arraycopy(gkVar.a, ((int) (j - c01Var.a)) + gkVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == c01Var.b) {
                c01Var = (c01) c01Var.d;
            }
        }
        return c01Var;
    }

    public static c01 f(c01 c01Var, zb3 zb3Var, cf1 cf1Var, o58 o58Var) {
        boolean z;
        if (zb3Var.getFlag(1073741824)) {
            long j = cf1Var.b;
            int i = 1;
            o58Var.K(1);
            c01 e = e(c01Var, j, o58Var.a, 1);
            long j2 = j + 1;
            byte b = o58Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            n63 n63Var = zb3Var.b;
            byte[] bArr = n63Var.a;
            if (bArr == null) {
                n63Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            c01Var = e(e, j2, n63Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                o58Var.K(2);
                c01Var = e(c01Var, j3, o58Var.a, 2);
                j3 += 2;
                i = o58Var.H();
            }
            int[] iArr = n63Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = n63Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                o58Var.K(i3);
                c01Var = e(c01Var, j3, o58Var.a, i3);
                j3 += i3;
                o58Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = o58Var.H();
                    iArr2[i4] = o58Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = cf1Var.a - ((int) (j3 - cf1Var.b));
            }
            cac cacVar = (cac) cf1Var.c;
            String str = nkc.a;
            byte[] bArr2 = cacVar.b;
            byte[] bArr3 = n63Var.a;
            byte b2 = cacVar.a;
            int i5 = cacVar.c;
            int i6 = cacVar.d;
            n63Var.f = i;
            n63Var.d = iArr;
            n63Var.e = iArr2;
            n63Var.b = bArr2;
            n63Var.a = bArr3;
            n63Var.c = b2;
            n63Var.g = i5;
            n63Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = n63Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                m63 m63Var = n63Var.j;
                m63Var.getClass();
                m63Var.a(i5, i6);
            }
            long j4 = cf1Var.b;
            int i7 = (int) (j3 - j4);
            cf1Var.b = j4 + i7;
            cf1Var.a -= i7;
        }
        if (zb3Var.hasSupplementalData()) {
            o58Var.K(4);
            c01 e2 = e(c01Var, cf1Var.b, o58Var.a, 4);
            int E = o58Var.E();
            cf1Var.b += 4;
            cf1Var.a -= 4;
            zb3Var.b(E);
            c01 d = d(e2, cf1Var.b, zb3Var.c, E);
            cf1Var.b += E;
            int i8 = cf1Var.a - E;
            cf1Var.a = i8;
            ByteBuffer byteBuffer = zb3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                zb3Var.f.clear();
            } else {
                zb3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, cf1Var.b, zb3Var.f, cf1Var.a);
        }
        zb3Var.b(cf1Var.a);
        return d(c01Var, cf1Var.b, zb3Var.c, cf1Var.a);
    }

    public final void a(c01 c01Var) {
        if (((gk) c01Var.c) == null) {
            return;
        }
        x27 x27Var = this.a;
        synchronized (x27Var) {
            ((me3) x27Var.d).c.z(c01Var);
            c01 c01Var2 = c01Var;
            while (c01Var2 != null) {
                gk gkVar = (gk) c01Var2.c;
                gkVar.getClass();
                x27Var.f0(gkVar);
                c01Var2 = (c01) c01Var2.d;
                if (c01Var2 == null || ((gk) c01Var2.c) == null) {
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
                x27 x27Var = this.a;
                gk gkVar = (gk) c01Var.c;
                synchronized (x27Var) {
                    ((me3) x27Var.d).c.y(gkVar);
                    x27Var.f0(gkVar);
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
        gk a;
        c01 c01Var = this.f;
        if (((gk) c01Var.c) == null) {
            x27 x27Var = this.a;
            synchronized (x27Var) {
                a = ((me3) x27Var.d).c.a();
                ((HashMap) x27Var.b).put(a, (zn8) x27Var.c);
                le3 le3Var = (le3) ((me3) x27Var.d).o.get((zn8) x27Var.c);
                if (le3Var != null) {
                    le3Var.a();
                }
            }
            c01 c01Var2 = new c01(this.f.b, this.b);
            c01Var.c = a;
            c01Var.d = c01Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
