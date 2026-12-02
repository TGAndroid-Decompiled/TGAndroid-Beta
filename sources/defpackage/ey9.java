package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class ey9 {
    public final o17 a;
    public final int b;
    public final d38 c;
    public rz0 d;
    public rz0 e;
    public rz0 f;
    public long g;

    public ey9(o17 o17Var) {
        this.a = o17Var;
        synchronized (o17Var) {
            zf0 zf0Var = ((de3) o17Var.d).c;
        }
        this.b = 65536;
        this.c = new d38(32);
        rz0 rz0Var = new rz0(0L, 65536);
        this.d = rz0Var;
        this.e = rz0Var;
        this.f = rz0Var;
    }

    public static rz0 d(rz0 rz0Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= rz0Var.b) {
            rz0Var = (rz0) rz0Var.d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (rz0Var.b - j));
            uj ujVar = (uj) rz0Var.c;
            byteBuffer.put(ujVar.a, ((int) (j - rz0Var.a)) + ujVar.b, min);
            i -= min;
            j += min;
            if (j == rz0Var.b) {
                rz0Var = (rz0) rz0Var.d;
            }
        }
        return rz0Var;
    }

    public static rz0 e(rz0 rz0Var, long j, byte[] bArr, int i) {
        while (j >= rz0Var.b) {
            rz0Var = (rz0) rz0Var.d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (rz0Var.b - j));
            uj ujVar = (uj) rz0Var.c;
            System.arraycopy(ujVar.a, ((int) (j - rz0Var.a)) + ujVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == rz0Var.b) {
                rz0Var = (rz0) rz0Var.d;
            }
        }
        return rz0Var;
    }

    public static rz0 f(rz0 rz0Var, rb3 rb3Var, se1 se1Var, d38 d38Var) {
        boolean z;
        if (rb3Var.getFlag(1073741824)) {
            long j = se1Var.b;
            int i = 1;
            d38Var.K(1);
            rz0 e = e(rz0Var, j, d38Var.a, 1);
            long j2 = j + 1;
            byte b = d38Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            f63 f63Var = rb3Var.b;
            byte[] bArr = f63Var.a;
            if (bArr == null) {
                f63Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            rz0Var = e(e, j2, f63Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                d38Var.K(2);
                rz0Var = e(rz0Var, j3, d38Var.a, 2);
                j3 += 2;
                i = d38Var.H();
            }
            int[] iArr = f63Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = f63Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                d38Var.K(i3);
                rz0Var = e(rz0Var, j3, d38Var.a, i3);
                j3 += i3;
                d38Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = d38Var.H();
                    iArr2[i4] = d38Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = se1Var.a - ((int) (j3 - se1Var.b));
            }
            u7c u7cVar = (u7c) se1Var.c;
            String str = hic.a;
            byte[] bArr2 = u7cVar.b;
            byte[] bArr3 = f63Var.a;
            byte b2 = u7cVar.a;
            int i5 = u7cVar.c;
            int i6 = u7cVar.d;
            f63Var.f = i;
            f63Var.d = iArr;
            f63Var.e = iArr2;
            f63Var.b = bArr2;
            f63Var.a = bArr3;
            f63Var.c = b2;
            f63Var.g = i5;
            f63Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = f63Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                e63 e63Var = f63Var.j;
                e63Var.getClass();
                e63Var.a(i5, i6);
            }
            long j4 = se1Var.b;
            int i7 = (int) (j3 - j4);
            se1Var.b = j4 + i7;
            se1Var.a -= i7;
        }
        if (rb3Var.hasSupplementalData()) {
            d38Var.K(4);
            rz0 e2 = e(rz0Var, se1Var.b, d38Var.a, 4);
            int E = d38Var.E();
            se1Var.b += 4;
            se1Var.a -= 4;
            rb3Var.c(E);
            rz0 d = d(e2, se1Var.b, rb3Var.c, E);
            se1Var.b += E;
            int i8 = se1Var.a - E;
            se1Var.a = i8;
            ByteBuffer byteBuffer = rb3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                rb3Var.f.clear();
            } else {
                rb3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, se1Var.b, rb3Var.f, se1Var.a);
        }
        rb3Var.c(se1Var.a);
        return d(rz0Var, se1Var.b, rb3Var.c, se1Var.a);
    }

    public final void a(rz0 rz0Var) {
        if (((uj) rz0Var.c) == null) {
            return;
        }
        o17 o17Var = this.a;
        synchronized (o17Var) {
            ((de3) o17Var.d).c.z(rz0Var);
            rz0 rz0Var2 = rz0Var;
            while (rz0Var2 != null) {
                uj ujVar = (uj) rz0Var2.c;
                ujVar.getClass();
                o17Var.i0(ujVar);
                rz0Var2 = (rz0) rz0Var2.d;
                if (rz0Var2 == null || ((uj) rz0Var2.c) == null) {
                    rz0Var2 = null;
                }
            }
        }
        rz0Var.c = null;
        rz0Var.d = null;
    }

    public final void b(long j) {
        rz0 rz0Var;
        if (j != -1) {
            while (true) {
                rz0Var = this.d;
                if (j < rz0Var.b) {
                    break;
                }
                o17 o17Var = this.a;
                uj ujVar = (uj) rz0Var.c;
                synchronized (o17Var) {
                    ((de3) o17Var.d).c.y(ujVar);
                    o17Var.i0(ujVar);
                }
                rz0 rz0Var2 = this.d;
                rz0Var2.c = null;
                rz0Var2.d = null;
                this.d = (rz0) rz0Var2.d;
            }
            if (this.e.a < rz0Var.a) {
                this.e = rz0Var;
            }
        }
    }

    public final int c(int i) {
        uj a;
        rz0 rz0Var = this.f;
        if (((uj) rz0Var.c) == null) {
            o17 o17Var = this.a;
            synchronized (o17Var) {
                a = ((de3) o17Var.d).c.a();
                ((HashMap) o17Var.b).put(a, (ol8) o17Var.c);
                ce3 ce3Var = (ce3) ((de3) o17Var.d).o.get((ol8) o17Var.c);
                if (ce3Var != null) {
                    ce3Var.a();
                }
            }
            rz0 rz0Var2 = new rz0(this.f.b, this.b);
            rz0Var.c = a;
            rz0Var.d = rz0Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
