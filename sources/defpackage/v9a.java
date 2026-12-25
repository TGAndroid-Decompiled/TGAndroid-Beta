package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class v9a {
    public final z63 a;
    public final int b;
    public final yd8 c;
    public p11 d;
    public p11 e;
    public p11 f;
    public long g;

    public v9a(z63 z63Var) {
        this.a = z63Var;
        synchronized (z63Var) {
            ((wh3) z63Var.d).c.getClass();
        }
        this.b = 65536;
        this.c = new yd8(32);
        p11 p11Var = new p11(0L, 65536);
        this.d = p11Var;
        this.e = p11Var;
        this.f = p11Var;
    }

    public static p11 d(p11 p11Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= p11Var.b) {
            p11Var = (p11) p11Var.d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (p11Var.b - j));
            il ilVar = (il) p11Var.c;
            byteBuffer.put(ilVar.a, ((int) (j - p11Var.a)) + ilVar.b, min);
            i -= min;
            j += min;
            if (j == p11Var.b) {
                p11Var = (p11) p11Var.d;
            }
        }
        return p11Var;
    }

    public static p11 e(p11 p11Var, long j, byte[] bArr, int i) {
        while (j >= p11Var.b) {
            p11Var = (p11) p11Var.d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (p11Var.b - j));
            il ilVar = (il) p11Var.c;
            System.arraycopy(ilVar.a, ((int) (j - p11Var.a)) + ilVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == p11Var.b) {
                p11Var = (p11) p11Var.d;
            }
        }
        return p11Var;
    }

    public static p11 f(p11 p11Var, ze3 ze3Var, ug1 ug1Var, yd8 yd8Var) {
        boolean z;
        if (ze3Var.getFlag(1073741824)) {
            long j = ug1Var.b;
            int i = 1;
            yd8Var.K(1);
            p11 e = e(p11Var, j, yd8Var.a, 1);
            long j2 = j + 1;
            byte b = yd8Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            g93 g93Var = ze3Var.b;
            byte[] bArr = g93Var.a;
            if (bArr == null) {
                g93Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            p11Var = e(e, j2, g93Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                yd8Var.K(2);
                p11Var = e(p11Var, j3, yd8Var.a, 2);
                j3 += 2;
                i = yd8Var.H();
            }
            int[] iArr = g93Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = g93Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                yd8Var.K(i3);
                p11Var = e(p11Var, j3, yd8Var.a, i3);
                j3 += i3;
                yd8Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = yd8Var.H();
                    iArr2[i4] = yd8Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = ug1Var.a - ((int) (j3 - ug1Var.b));
            }
            klc klcVar = (klc) ug1Var.c;
            String str = swc.a;
            byte[] bArr2 = klcVar.b;
            byte[] bArr3 = g93Var.a;
            byte b2 = klcVar.a;
            int i5 = klcVar.c;
            int i6 = klcVar.d;
            g93Var.f = i;
            g93Var.d = iArr;
            g93Var.e = iArr2;
            g93Var.b = bArr2;
            g93Var.a = bArr3;
            g93Var.c = b2;
            g93Var.g = i5;
            g93Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = g93Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                f93 f93Var = g93Var.j;
                f93Var.getClass();
                f93Var.a(i5, i6);
            }
            long j4 = ug1Var.b;
            int i7 = (int) (j3 - j4);
            ug1Var.b = j4 + i7;
            ug1Var.a -= i7;
        }
        if (ze3Var.hasSupplementalData()) {
            yd8Var.K(4);
            p11 e2 = e(p11Var, ug1Var.b, yd8Var.a, 4);
            int E = yd8Var.E();
            ug1Var.b += 4;
            ug1Var.a -= 4;
            ze3Var.b(E);
            p11 d = d(e2, ug1Var.b, ze3Var.c, E);
            ug1Var.b += E;
            int i8 = ug1Var.a - E;
            ug1Var.a = i8;
            ByteBuffer byteBuffer = ze3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                ze3Var.f.clear();
            } else {
                ze3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, ug1Var.b, ze3Var.f, ug1Var.a);
        }
        ze3Var.b(ug1Var.a);
        return d(p11Var, ug1Var.b, ze3Var.c, ug1Var.a);
    }

    public final void a(p11 p11Var) {
        if (((il) p11Var.c) == null) {
            return;
        }
        z63 z63Var = this.a;
        synchronized (z63Var) {
            ((wh3) z63Var.d).c.z(p11Var);
            p11 p11Var2 = p11Var;
            while (p11Var2 != null) {
                il ilVar = (il) p11Var2.c;
                ilVar.getClass();
                z63Var.z(ilVar);
                p11Var2 = (p11) p11Var2.d;
                if (p11Var2 == null || ((il) p11Var2.c) == null) {
                    p11Var2 = null;
                }
            }
        }
        p11Var.c = null;
        p11Var.d = null;
    }

    public final void b(long j) {
        p11 p11Var;
        if (j != -1) {
            while (true) {
                p11Var = this.d;
                if (j < p11Var.b) {
                    break;
                }
                z63 z63Var = this.a;
                il ilVar = (il) p11Var.c;
                synchronized (z63Var) {
                    ((wh3) z63Var.d).c.y(ilVar);
                    z63Var.z(ilVar);
                }
                p11 p11Var2 = this.d;
                p11Var2.c = null;
                p11Var2.d = null;
                this.d = (p11) p11Var2.d;
            }
            if (this.e.a < p11Var.a) {
                this.e = p11Var;
            }
        }
    }

    public final int c(int i) {
        il a;
        p11 p11Var = this.f;
        if (((il) p11Var.c) == null) {
            z63 z63Var = this.a;
            synchronized (z63Var) {
                a = ((wh3) z63Var.d).c.a();
                ((HashMap) z63Var.b).put(a, (jw8) z63Var.c);
                vh3 vh3Var = (vh3) ((wh3) z63Var.d).p.get((jw8) z63Var.c);
                if (vh3Var != null) {
                    vh3Var.a();
                }
            }
            p11 p11Var2 = new p11(this.f.b, this.b);
            p11Var.c = a;
            p11Var.d = p11Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
