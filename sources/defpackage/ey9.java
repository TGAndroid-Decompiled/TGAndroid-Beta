package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class ey9 {
    public final p17 a;
    public final int b;
    public final d38 c;
    public sz0 d;
    public sz0 e;
    public sz0 f;
    public long g;

    public ey9(p17 p17Var) {
        this.a = p17Var;
        synchronized (p17Var) {
            ag0 ag0Var = ((ee3) p17Var.d).c;
        }
        this.b = 65536;
        this.c = new d38(32);
        sz0 sz0Var = new sz0(0L, 65536);
        this.d = sz0Var;
        this.e = sz0Var;
        this.f = sz0Var;
    }

    public static sz0 d(sz0 sz0Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= sz0Var.b) {
            sz0Var = (sz0) sz0Var.d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (sz0Var.b - j));
            vj vjVar = (vj) sz0Var.c;
            byteBuffer.put(vjVar.a, ((int) (j - sz0Var.a)) + vjVar.b, min);
            i -= min;
            j += min;
            if (j == sz0Var.b) {
                sz0Var = (sz0) sz0Var.d;
            }
        }
        return sz0Var;
    }

    public static sz0 e(sz0 sz0Var, long j, byte[] bArr, int i) {
        while (j >= sz0Var.b) {
            sz0Var = (sz0) sz0Var.d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (sz0Var.b - j));
            vj vjVar = (vj) sz0Var.c;
            System.arraycopy(vjVar.a, ((int) (j - sz0Var.a)) + vjVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == sz0Var.b) {
                sz0Var = (sz0) sz0Var.d;
            }
        }
        return sz0Var;
    }

    public static sz0 f(sz0 sz0Var, sb3 sb3Var, te1 te1Var, d38 d38Var) {
        boolean z;
        if (sb3Var.getFlag(1073741824)) {
            long j = te1Var.b;
            int i = 1;
            d38Var.K(1);
            sz0 e = e(sz0Var, j, d38Var.a, 1);
            long j2 = j + 1;
            byte b = d38Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            g63 g63Var = sb3Var.b;
            byte[] bArr = g63Var.a;
            if (bArr == null) {
                g63Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            sz0Var = e(e, j2, g63Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                d38Var.K(2);
                sz0Var = e(sz0Var, j3, d38Var.a, 2);
                j3 += 2;
                i = d38Var.H();
            }
            int[] iArr = g63Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = g63Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                d38Var.K(i3);
                sz0Var = e(sz0Var, j3, d38Var.a, i3);
                j3 += i3;
                d38Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = d38Var.H();
                    iArr2[i4] = d38Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = te1Var.a - ((int) (j3 - te1Var.b));
            }
            u7c u7cVar = (u7c) te1Var.c;
            String str = hic.a;
            byte[] bArr2 = u7cVar.b;
            byte[] bArr3 = g63Var.a;
            byte b2 = u7cVar.a;
            int i5 = u7cVar.c;
            int i6 = u7cVar.d;
            g63Var.f = i;
            g63Var.d = iArr;
            g63Var.e = iArr2;
            g63Var.b = bArr2;
            g63Var.a = bArr3;
            g63Var.c = b2;
            g63Var.g = i5;
            g63Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = g63Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                f63 f63Var = g63Var.j;
                f63Var.getClass();
                f63Var.a(i5, i6);
            }
            long j4 = te1Var.b;
            int i7 = (int) (j3 - j4);
            te1Var.b = j4 + i7;
            te1Var.a -= i7;
        }
        if (sb3Var.hasSupplementalData()) {
            d38Var.K(4);
            sz0 e2 = e(sz0Var, te1Var.b, d38Var.a, 4);
            int E = d38Var.E();
            te1Var.b += 4;
            te1Var.a -= 4;
            sb3Var.c(E);
            sz0 d = d(e2, te1Var.b, sb3Var.c, E);
            te1Var.b += E;
            int i8 = te1Var.a - E;
            te1Var.a = i8;
            ByteBuffer byteBuffer = sb3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                sb3Var.f.clear();
            } else {
                sb3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, te1Var.b, sb3Var.f, te1Var.a);
        }
        sb3Var.c(te1Var.a);
        return d(sz0Var, te1Var.b, sb3Var.c, te1Var.a);
    }

    public final void a(sz0 sz0Var) {
        if (((vj) sz0Var.c) == null) {
            return;
        }
        p17 p17Var = this.a;
        synchronized (p17Var) {
            ((ee3) p17Var.d).c.z(sz0Var);
            sz0 sz0Var2 = sz0Var;
            while (sz0Var2 != null) {
                vj vjVar = (vj) sz0Var2.c;
                vjVar.getClass();
                p17Var.i0(vjVar);
                sz0Var2 = (sz0) sz0Var2.d;
                if (sz0Var2 == null || ((vj) sz0Var2.c) == null) {
                    sz0Var2 = null;
                }
            }
        }
        sz0Var.c = null;
        sz0Var.d = null;
    }

    public final void b(long j) {
        sz0 sz0Var;
        if (j != -1) {
            while (true) {
                sz0Var = this.d;
                if (j < sz0Var.b) {
                    break;
                }
                p17 p17Var = this.a;
                vj vjVar = (vj) sz0Var.c;
                synchronized (p17Var) {
                    ((ee3) p17Var.d).c.y(vjVar);
                    p17Var.i0(vjVar);
                }
                sz0 sz0Var2 = this.d;
                sz0Var2.c = null;
                sz0Var2.d = null;
                this.d = (sz0) sz0Var2.d;
            }
            if (this.e.a < sz0Var.a) {
                this.e = sz0Var;
            }
        }
    }

    public final int c(int i) {
        vj a;
        sz0 sz0Var = this.f;
        if (((vj) sz0Var.c) == null) {
            p17 p17Var = this.a;
            synchronized (p17Var) {
                a = ((ee3) p17Var.d).c.a();
                ((HashMap) p17Var.b).put(a, (ol8) p17Var.c);
                de3 de3Var = (de3) ((ee3) p17Var.d).o.get((ol8) p17Var.c);
                if (de3Var != null) {
                    de3Var.a();
                }
            }
            sz0 sz0Var2 = new sz0(this.f.b, this.b);
            sz0Var.c = a;
            sz0Var.d = sz0Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
