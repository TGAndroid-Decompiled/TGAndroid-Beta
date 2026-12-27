package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class naa {
    public final t63 a;
    public final int b;
    public final te8 c;
    public k11 d;
    public k11 e;
    public k11 f;
    public long g;

    public naa(t63 t63Var) {
        this.a = t63Var;
        synchronized (t63Var) {
            ((qh3) t63Var.d).c.getClass();
        }
        this.b = 65536;
        this.c = new te8(32);
        k11 k11Var = new k11(0L, 65536);
        this.d = k11Var;
        this.e = k11Var;
        this.f = k11Var;
    }

    public static k11 d(k11 k11Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= k11Var.b) {
            k11Var = (k11) k11Var.d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (k11Var.b - j));
            gl glVar = (gl) k11Var.c;
            byteBuffer.put(glVar.a, ((int) (j - k11Var.a)) + glVar.b, min);
            i -= min;
            j += min;
            if (j == k11Var.b) {
                k11Var = (k11) k11Var.d;
            }
        }
        return k11Var;
    }

    public static k11 e(k11 k11Var, long j, byte[] bArr, int i) {
        while (j >= k11Var.b) {
            k11Var = (k11) k11Var.d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (k11Var.b - j));
            gl glVar = (gl) k11Var.c;
            System.arraycopy(glVar.a, ((int) (j - k11Var.a)) + glVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == k11Var.b) {
                k11Var = (k11) k11Var.d;
            }
        }
        return k11Var;
    }

    public static k11 f(k11 k11Var, te3 te3Var, qg1 qg1Var, te8 te8Var) {
        boolean z;
        if (te3Var.getFlag(1073741824)) {
            long j = qg1Var.b;
            int i = 1;
            te8Var.K(1);
            k11 e = e(k11Var, j, te8Var.a, 1);
            long j2 = j + 1;
            byte b = te8Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            z83 z83Var = te3Var.b;
            byte[] bArr = z83Var.a;
            if (bArr == null) {
                z83Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            k11Var = e(e, j2, z83Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                te8Var.K(2);
                k11Var = e(k11Var, j3, te8Var.a, 2);
                j3 += 2;
                i = te8Var.H();
            }
            int[] iArr = z83Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = z83Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                te8Var.K(i3);
                k11Var = e(k11Var, j3, te8Var.a, i3);
                j3 += i3;
                te8Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = te8Var.H();
                    iArr2[i4] = te8Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = qg1Var.a - ((int) (j3 - qg1Var.b));
            }
            y5e y5eVar = (y5e) qg1Var.c;
            String str = ghe.a;
            byte[] bArr2 = y5eVar.b;
            byte[] bArr3 = z83Var.a;
            byte b2 = y5eVar.a;
            int i5 = y5eVar.c;
            int i6 = y5eVar.d;
            z83Var.f = i;
            z83Var.d = iArr;
            z83Var.e = iArr2;
            z83Var.b = bArr2;
            z83Var.a = bArr3;
            z83Var.c = b2;
            z83Var.g = i5;
            z83Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = z83Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                y83 y83Var = z83Var.j;
                y83Var.getClass();
                y83Var.a(i5, i6);
            }
            long j4 = qg1Var.b;
            int i7 = (int) (j3 - j4);
            qg1Var.b = j4 + i7;
            qg1Var.a -= i7;
        }
        if (te3Var.hasSupplementalData()) {
            te8Var.K(4);
            k11 e2 = e(k11Var, qg1Var.b, te8Var.a, 4);
            int E = te8Var.E();
            qg1Var.b += 4;
            qg1Var.a -= 4;
            te3Var.b(E);
            k11 d = d(e2, qg1Var.b, te3Var.c, E);
            qg1Var.b += E;
            int i8 = qg1Var.a - E;
            qg1Var.a = i8;
            ByteBuffer byteBuffer = te3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                te3Var.f.clear();
            } else {
                te3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, qg1Var.b, te3Var.f, qg1Var.a);
        }
        te3Var.b(qg1Var.a);
        return d(k11Var, qg1Var.b, te3Var.c, qg1Var.a);
    }

    public final void a(k11 k11Var) {
        if (((gl) k11Var.c) == null) {
            return;
        }
        t63 t63Var = this.a;
        synchronized (t63Var) {
            ((qh3) t63Var.d).c.z(k11Var);
            k11 k11Var2 = k11Var;
            while (k11Var2 != null) {
                gl glVar = (gl) k11Var2.c;
                glVar.getClass();
                t63Var.z(glVar);
                k11Var2 = (k11) k11Var2.d;
                if (k11Var2 == null || ((gl) k11Var2.c) == null) {
                    k11Var2 = null;
                }
            }
        }
        k11Var.c = null;
        k11Var.d = null;
    }

    public final void b(long j) {
        k11 k11Var;
        if (j != -1) {
            while (true) {
                k11Var = this.d;
                if (j < k11Var.b) {
                    break;
                }
                t63 t63Var = this.a;
                gl glVar = (gl) k11Var.c;
                synchronized (t63Var) {
                    ((qh3) t63Var.d).c.y(glVar);
                    t63Var.z(glVar);
                }
                k11 k11Var2 = this.d;
                k11Var2.c = null;
                k11Var2.d = null;
                this.d = (k11) k11Var2.d;
            }
            if (this.e.a < k11Var.a) {
                this.e = k11Var;
            }
        }
    }

    public final int c(int i) {
        gl a;
        k11 k11Var = this.f;
        if (((gl) k11Var.c) == null) {
            t63 t63Var = this.a;
            synchronized (t63Var) {
                a = ((qh3) t63Var.d).c.a();
                ((HashMap) t63Var.b).put(a, (ex8) t63Var.c);
                ph3 ph3Var = (ph3) ((qh3) t63Var.d).p.get((ex8) t63Var.c);
                if (ph3Var != null) {
                    ph3Var.a();
                }
            }
            k11 k11Var2 = new k11(this.f.b, this.b);
            k11Var.c = a;
            k11Var.d = k11Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
