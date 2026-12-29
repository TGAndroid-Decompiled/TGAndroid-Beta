package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class r2a {
    public final cl2 a;
    public final int b;
    public final r88 c;
    public j01 d;
    public j01 e;
    public j01 f;
    public long g;

    public r2a(cl2 cl2Var) {
        this.a = cl2Var;
        synchronized (cl2Var) {
            ((we3) cl2Var.d).c.getClass();
        }
        this.b = 65536;
        this.c = new r88(32);
        j01 j01Var = new j01(0L, 65536);
        this.d = j01Var;
        this.e = j01Var;
        this.f = j01Var;
    }

    public static j01 d(j01 j01Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= j01Var.b) {
            j01Var = (j01) j01Var.d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (j01Var.b - j));
            tk tkVar = (tk) j01Var.c;
            byteBuffer.put(tkVar.a, ((int) (j - j01Var.a)) + tkVar.b, min);
            i -= min;
            j += min;
            if (j == j01Var.b) {
                j01Var = (j01) j01Var.d;
            }
        }
        return j01Var;
    }

    public static j01 e(j01 j01Var, long j, byte[] bArr, int i) {
        while (j >= j01Var.b) {
            j01Var = (j01) j01Var.d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (j01Var.b - j));
            tk tkVar = (tk) j01Var.c;
            System.arraycopy(tkVar.a, ((int) (j - j01Var.a)) + tkVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == j01Var.b) {
                j01Var = (j01) j01Var.d;
            }
        }
        return j01Var;
    }

    public static j01 f(j01 j01Var, xb3 xb3Var, if1 if1Var, r88 r88Var) {
        boolean z;
        if (xb3Var.getFlag(1073741824)) {
            long j = if1Var.b;
            int i = 1;
            r88Var.K(1);
            j01 e = e(j01Var, j, r88Var.a, 1);
            long j2 = j + 1;
            byte b = r88Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            e63 e63Var = xb3Var.b;
            byte[] bArr = e63Var.a;
            if (bArr == null) {
                e63Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            j01Var = e(e, j2, e63Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                r88Var.K(2);
                j01Var = e(j01Var, j3, r88Var.a, 2);
                j3 += 2;
                i = r88Var.H();
            }
            int[] iArr = e63Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = e63Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                r88Var.K(i3);
                j01Var = e(j01Var, j3, r88Var.a, i3);
                j3 += i3;
                r88Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = r88Var.H();
                    iArr2[i4] = r88Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = if1Var.a - ((int) (j3 - if1Var.b));
            }
            d0f d0fVar = (d0f) if1Var.c;
            String str = lbf.a;
            byte[] bArr2 = d0fVar.b;
            byte[] bArr3 = e63Var.a;
            byte b2 = d0fVar.a;
            int i5 = d0fVar.c;
            int i6 = d0fVar.d;
            e63Var.f = i;
            e63Var.d = iArr;
            e63Var.e = iArr2;
            e63Var.b = bArr2;
            e63Var.a = bArr3;
            e63Var.c = b2;
            e63Var.g = i5;
            e63Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = e63Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                d63 d63Var = e63Var.j;
                d63Var.getClass();
                d63Var.a(i5, i6);
            }
            long j4 = if1Var.b;
            int i7 = (int) (j3 - j4);
            if1Var.b = j4 + i7;
            if1Var.a -= i7;
        }
        if (xb3Var.hasSupplementalData()) {
            r88Var.K(4);
            j01 e2 = e(j01Var, if1Var.b, r88Var.a, 4);
            int E = r88Var.E();
            if1Var.b += 4;
            if1Var.a -= 4;
            xb3Var.b(E);
            j01 d = d(e2, if1Var.b, xb3Var.c, E);
            if1Var.b += E;
            int i8 = if1Var.a - E;
            if1Var.a = i8;
            ByteBuffer byteBuffer = xb3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                xb3Var.f.clear();
            } else {
                xb3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, if1Var.b, xb3Var.f, if1Var.a);
        }
        xb3Var.b(if1Var.a);
        return d(j01Var, if1Var.b, xb3Var.c, if1Var.a);
    }

    public final void a(j01 j01Var) {
        if (((tk) j01Var.c) == null) {
            return;
        }
        cl2 cl2Var = this.a;
        synchronized (cl2Var) {
            ((we3) cl2Var.d).c.z(j01Var);
            j01 j01Var2 = j01Var;
            while (j01Var2 != null) {
                tk tkVar = (tk) j01Var2.c;
                tkVar.getClass();
                cl2Var.G(tkVar);
                j01Var2 = (j01) j01Var2.d;
                if (j01Var2 == null || ((tk) j01Var2.c) == null) {
                    j01Var2 = null;
                }
            }
        }
        j01Var.c = null;
        j01Var.d = null;
    }

    public final void b(long j) {
        j01 j01Var;
        if (j != -1) {
            while (true) {
                j01Var = this.d;
                if (j < j01Var.b) {
                    break;
                }
                cl2 cl2Var = this.a;
                tk tkVar = (tk) j01Var.c;
                synchronized (cl2Var) {
                    ((we3) cl2Var.d).c.y(tkVar);
                    cl2Var.G(tkVar);
                }
                j01 j01Var2 = this.d;
                j01Var2.c = null;
                j01Var2.d = null;
                this.d = (j01) j01Var2.d;
            }
            if (this.e.a < j01Var.a) {
                this.e = j01Var;
            }
        }
    }

    public final int c(int i) {
        tk a;
        j01 j01Var = this.f;
        if (((tk) j01Var.c) == null) {
            cl2 cl2Var = this.a;
            synchronized (cl2Var) {
                a = ((we3) cl2Var.d).c.a();
                ((HashMap) cl2Var.b).put(a, (mq8) cl2Var.c);
                ve3 ve3Var = (ve3) ((we3) cl2Var.d).p.get((mq8) cl2Var.c);
                if (ve3Var != null) {
                    ve3Var.a();
                }
            }
            j01 j01Var2 = new j01(this.f.b, this.b);
            j01Var.c = a;
            j01Var.d = j01Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
