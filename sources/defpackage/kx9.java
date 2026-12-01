package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class kx9 {
    public final u07 a;
    public final int b;
    public final j28 c;
    public fz0 d;
    public fz0 e;
    public fz0 f;
    public long g;

    public kx9(u07 u07Var) {
        this.a = u07Var;
        synchronized (u07Var) {
            mf0 mf0Var = ((kd3) u07Var.d).c;
        }
        this.b = 65536;
        this.c = new j28(32);
        fz0 fz0Var = new fz0(0L, 65536);
        this.d = fz0Var;
        this.e = fz0Var;
        this.f = fz0Var;
    }

    public static fz0 d(fz0 fz0Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= fz0Var.b) {
            fz0Var = (fz0) fz0Var.d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (fz0Var.b - j));
            mj mjVar = (mj) fz0Var.c;
            byteBuffer.put(mjVar.a, ((int) (j - fz0Var.a)) + mjVar.b, min);
            i -= min;
            j += min;
            if (j == fz0Var.b) {
                fz0Var = (fz0) fz0Var.d;
            }
        }
        return fz0Var;
    }

    public static fz0 e(fz0 fz0Var, long j, byte[] bArr, int i) {
        while (j >= fz0Var.b) {
            fz0Var = (fz0) fz0Var.d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (fz0Var.b - j));
            mj mjVar = (mj) fz0Var.c;
            System.arraycopy(mjVar.a, ((int) (j - fz0Var.a)) + mjVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == fz0Var.b) {
                fz0Var = (fz0) fz0Var.d;
            }
        }
        return fz0Var;
    }

    public static fz0 f(fz0 fz0Var, ya3 ya3Var, ge1 ge1Var, j28 j28Var) {
        boolean z;
        if (ya3Var.getFlag(1073741824)) {
            long j = ge1Var.b;
            int i = 1;
            j28Var.K(1);
            fz0 e = e(fz0Var, j, j28Var.a, 1);
            long j2 = j + 1;
            byte b = j28Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            m53 m53Var = ya3Var.b;
            byte[] bArr = m53Var.a;
            if (bArr == null) {
                m53Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            fz0Var = e(e, j2, m53Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                j28Var.K(2);
                fz0Var = e(fz0Var, j3, j28Var.a, 2);
                j3 += 2;
                i = j28Var.H();
            }
            int[] iArr = m53Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = m53Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                j28Var.K(i3);
                fz0Var = e(fz0Var, j3, j28Var.a, i3);
                j3 += i3;
                j28Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = j28Var.H();
                    iArr2[i4] = j28Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = ge1Var.a - ((int) (j3 - ge1Var.b));
            }
            w6c w6cVar = (w6c) ge1Var.c;
            String str = ghc.a;
            byte[] bArr2 = w6cVar.b;
            byte[] bArr3 = m53Var.a;
            byte b2 = w6cVar.a;
            int i5 = w6cVar.c;
            int i6 = w6cVar.d;
            m53Var.f = i;
            m53Var.d = iArr;
            m53Var.e = iArr2;
            m53Var.b = bArr2;
            m53Var.a = bArr3;
            m53Var.c = b2;
            m53Var.g = i5;
            m53Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = m53Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                l53 l53Var = m53Var.j;
                l53Var.getClass();
                l53Var.a(i5, i6);
            }
            long j4 = ge1Var.b;
            int i7 = (int) (j3 - j4);
            ge1Var.b = j4 + i7;
            ge1Var.a -= i7;
        }
        if (ya3Var.hasSupplementalData()) {
            j28Var.K(4);
            fz0 e2 = e(fz0Var, ge1Var.b, j28Var.a, 4);
            int E = j28Var.E();
            ge1Var.b += 4;
            ge1Var.a -= 4;
            ya3Var.b(E);
            fz0 d = d(e2, ge1Var.b, ya3Var.c, E);
            ge1Var.b += E;
            int i8 = ge1Var.a - E;
            ge1Var.a = i8;
            ByteBuffer byteBuffer = ya3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                ya3Var.f.clear();
            } else {
                ya3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, ge1Var.b, ya3Var.f, ge1Var.a);
        }
        ya3Var.b(ge1Var.a);
        return d(fz0Var, ge1Var.b, ya3Var.c, ge1Var.a);
    }

    public final void a(fz0 fz0Var) {
        if (((mj) fz0Var.c) == null) {
            return;
        }
        u07 u07Var = this.a;
        synchronized (u07Var) {
            ((kd3) u07Var.d).c.z(fz0Var);
            fz0 fz0Var2 = fz0Var;
            while (fz0Var2 != null) {
                mj mjVar = (mj) fz0Var2.c;
                mjVar.getClass();
                u07Var.h0(mjVar);
                fz0Var2 = (fz0) fz0Var2.d;
                if (fz0Var2 == null || ((mj) fz0Var2.c) == null) {
                    fz0Var2 = null;
                }
            }
        }
        fz0Var.c = null;
        fz0Var.d = null;
    }

    public final void b(long j) {
        fz0 fz0Var;
        if (j != -1) {
            while (true) {
                fz0Var = this.d;
                if (j < fz0Var.b) {
                    break;
                }
                u07 u07Var = this.a;
                mj mjVar = (mj) fz0Var.c;
                synchronized (u07Var) {
                    ((kd3) u07Var.d).c.y(mjVar);
                    u07Var.h0(mjVar);
                }
                fz0 fz0Var2 = this.d;
                fz0Var2.c = null;
                fz0Var2.d = null;
                this.d = (fz0) fz0Var2.d;
            }
            if (this.e.a < fz0Var.a) {
                this.e = fz0Var;
            }
        }
    }

    public final int c(int i) {
        mj a;
        fz0 fz0Var = this.f;
        if (((mj) fz0Var.c) == null) {
            u07 u07Var = this.a;
            synchronized (u07Var) {
                a = ((kd3) u07Var.d).c.a();
                ((HashMap) u07Var.b).put(a, (uk8) u07Var.c);
                jd3 jd3Var = (jd3) ((kd3) u07Var.d).o.get((uk8) u07Var.c);
                if (jd3Var != null) {
                    jd3Var.a();
                }
            }
            fz0 fz0Var2 = new fz0(this.f.b, this.b);
            fz0Var.c = a;
            fz0Var.d = fz0Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
