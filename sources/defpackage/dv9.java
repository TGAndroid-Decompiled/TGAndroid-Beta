package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class dv9 {
    public final vy6 a;
    public final int b;
    public final b08 c;
    public uy0 d;
    public uy0 e;
    public uy0 f;
    public long g;

    public dv9(vy6 vy6Var) {
        this.a = vy6Var;
        synchronized (vy6Var) {
            cf0 cf0Var = ((nc3) vy6Var.d).c;
        }
        this.b = 65536;
        this.c = new b08(32);
        uy0 uy0Var = new uy0(0L, 65536);
        this.d = uy0Var;
        this.e = uy0Var;
        this.f = uy0Var;
    }

    public static uy0 d(uy0 uy0Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= uy0Var.b) {
            uy0Var = (uy0) uy0Var.d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (uy0Var.b - j));
            mj mjVar = (mj) uy0Var.c;
            byteBuffer.put(mjVar.a, ((int) (j - uy0Var.a)) + mjVar.b, min);
            i -= min;
            j += min;
            if (j == uy0Var.b) {
                uy0Var = (uy0) uy0Var.d;
            }
        }
        return uy0Var;
    }

    public static uy0 e(uy0 uy0Var, long j, byte[] bArr, int i) {
        while (j >= uy0Var.b) {
            uy0Var = (uy0) uy0Var.d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (uy0Var.b - j));
            mj mjVar = (mj) uy0Var.c;
            System.arraycopy(mjVar.a, ((int) (j - uy0Var.a)) + mjVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == uy0Var.b) {
                uy0Var = (uy0) uy0Var.d;
            }
        }
        return uy0Var;
    }

    public static uy0 f(uy0 uy0Var, ba3 ba3Var, ud1 ud1Var, b08 b08Var) {
        boolean z;
        if (ba3Var.getFlag(1073741824)) {
            long j = ud1Var.b;
            int i = 1;
            b08Var.K(1);
            uy0 e = e(uy0Var, j, b08Var.a, 1);
            long j2 = j + 1;
            byte b = b08Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            p43 p43Var = ba3Var.b;
            byte[] bArr = p43Var.a;
            if (bArr == null) {
                p43Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            uy0Var = e(e, j2, p43Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                b08Var.K(2);
                uy0Var = e(uy0Var, j3, b08Var.a, 2);
                j3 += 2;
                i = b08Var.H();
            }
            int[] iArr = p43Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = p43Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                b08Var.K(i3);
                uy0Var = e(uy0Var, j3, b08Var.a, i3);
                j3 += i3;
                b08Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = b08Var.H();
                    iArr2[i4] = b08Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = ud1Var.a - ((int) (j3 - ud1Var.b));
            }
            n4c n4cVar = (n4c) ud1Var.c;
            String str = xec.a;
            byte[] bArr2 = n4cVar.b;
            byte[] bArr3 = p43Var.a;
            byte b2 = n4cVar.a;
            int i5 = n4cVar.c;
            int i6 = n4cVar.d;
            p43Var.f = i;
            p43Var.d = iArr;
            p43Var.e = iArr2;
            p43Var.b = bArr2;
            p43Var.a = bArr3;
            p43Var.c = b2;
            p43Var.g = i5;
            p43Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = p43Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                o43 o43Var = p43Var.j;
                o43Var.getClass();
                o43Var.a(i5, i6);
            }
            long j4 = ud1Var.b;
            int i7 = (int) (j3 - j4);
            ud1Var.b = j4 + i7;
            ud1Var.a -= i7;
        }
        if (ba3Var.hasSupplementalData()) {
            b08Var.K(4);
            uy0 e2 = e(uy0Var, ud1Var.b, b08Var.a, 4);
            int E = b08Var.E();
            ud1Var.b += 4;
            ud1Var.a -= 4;
            ba3Var.c(E);
            uy0 d = d(e2, ud1Var.b, ba3Var.c, E);
            ud1Var.b += E;
            int i8 = ud1Var.a - E;
            ud1Var.a = i8;
            ByteBuffer byteBuffer = ba3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                ba3Var.f.clear();
            } else {
                ba3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, ud1Var.b, ba3Var.f, ud1Var.a);
        }
        ba3Var.c(ud1Var.a);
        return d(uy0Var, ud1Var.b, ba3Var.c, ud1Var.a);
    }

    public final void a(uy0 uy0Var) {
        if (((mj) uy0Var.c) == null) {
            return;
        }
        vy6 vy6Var = this.a;
        synchronized (vy6Var) {
            ((nc3) vy6Var.d).c.z(uy0Var);
            uy0 uy0Var2 = uy0Var;
            while (uy0Var2 != null) {
                mj mjVar = (mj) uy0Var2.c;
                mjVar.getClass();
                vy6Var.h0(mjVar);
                uy0Var2 = (uy0) uy0Var2.d;
                if (uy0Var2 == null || ((mj) uy0Var2.c) == null) {
                    uy0Var2 = null;
                }
            }
        }
        uy0Var.c = null;
        uy0Var.d = null;
    }

    public final void b(long j) {
        uy0 uy0Var;
        if (j != -1) {
            while (true) {
                uy0Var = this.d;
                if (j < uy0Var.b) {
                    break;
                }
                vy6 vy6Var = this.a;
                mj mjVar = (mj) uy0Var.c;
                synchronized (vy6Var) {
                    ((nc3) vy6Var.d).c.y(mjVar);
                    vy6Var.h0(mjVar);
                }
                uy0 uy0Var2 = this.d;
                uy0Var2.c = null;
                uy0Var2.d = null;
                this.d = (uy0) uy0Var2.d;
            }
            if (this.e.a < uy0Var.a) {
                this.e = uy0Var;
            }
        }
    }

    public final int c(int i) {
        mj a;
        uy0 uy0Var = this.f;
        if (((mj) uy0Var.c) == null) {
            vy6 vy6Var = this.a;
            synchronized (vy6Var) {
                a = ((nc3) vy6Var.d).c.a();
                ((HashMap) vy6Var.b).put(a, (ki8) vy6Var.c);
                mc3 mc3Var = (mc3) ((nc3) vy6Var.d).o.get((ki8) vy6Var.c);
                if (mc3Var != null) {
                    mc3Var.a();
                }
            }
            uy0 uy0Var2 = new uy0(this.f.b, this.b);
            uy0Var.c = a;
            uy0Var.d = uy0Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
