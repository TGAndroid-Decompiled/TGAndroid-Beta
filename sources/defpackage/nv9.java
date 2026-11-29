package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class nv9 {
    public final oz6 a;
    public final int b;
    public final n08 c;
    public tz0 d;
    public tz0 e;
    public tz0 f;
    public long g;

    public nv9(oz6 oz6Var) {
        this.a = oz6Var;
        synchronized (oz6Var) {
            cg0 cg0Var = ((md3) oz6Var.d).c;
        }
        this.b = 65536;
        this.c = new n08(32);
        tz0 tz0Var = new tz0(0L, 65536);
        this.d = tz0Var;
        this.e = tz0Var;
        this.f = tz0Var;
    }

    public static tz0 d(tz0 tz0Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= tz0Var.b) {
            tz0Var = (tz0) tz0Var.d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (tz0Var.b - j));
            nk nkVar = (nk) tz0Var.c;
            byteBuffer.put(nkVar.a, ((int) (j - tz0Var.a)) + nkVar.b, min);
            i -= min;
            j += min;
            if (j == tz0Var.b) {
                tz0Var = (tz0) tz0Var.d;
            }
        }
        return tz0Var;
    }

    public static tz0 e(tz0 tz0Var, long j, byte[] bArr, int i) {
        while (j >= tz0Var.b) {
            tz0Var = (tz0) tz0Var.d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (tz0Var.b - j));
            nk nkVar = (nk) tz0Var.c;
            System.arraycopy(nkVar.a, ((int) (j - tz0Var.a)) + nkVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == tz0Var.b) {
                tz0Var = (tz0) tz0Var.d;
            }
        }
        return tz0Var;
    }

    public static tz0 f(tz0 tz0Var, ab3 ab3Var, se1 se1Var, n08 n08Var) {
        boolean z;
        if (ab3Var.getFlag(1073741824)) {
            long j = se1Var.b;
            int i = 1;
            n08Var.K(1);
            tz0 e = e(tz0Var, j, n08Var.a, 1);
            long j2 = j + 1;
            byte b = n08Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            n53 n53Var = ab3Var.b;
            byte[] bArr = n53Var.a;
            if (bArr == null) {
                n53Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            tz0Var = e(e, j2, n53Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                n08Var.K(2);
                tz0Var = e(tz0Var, j3, n08Var.a, 2);
                j3 += 2;
                i = n08Var.H();
            }
            int[] iArr = n53Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = n53Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                n08Var.K(i3);
                tz0Var = e(tz0Var, j3, n08Var.a, i3);
                j3 += i3;
                n08Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = n08Var.H();
                    iArr2[i4] = n08Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = se1Var.a - ((int) (j3 - se1Var.b));
            }
            x4c x4cVar = (x4c) se1Var.c;
            String str = ifc.a;
            byte[] bArr2 = x4cVar.b;
            byte[] bArr3 = n53Var.a;
            byte b2 = x4cVar.a;
            int i5 = x4cVar.c;
            int i6 = x4cVar.d;
            n53Var.f = i;
            n53Var.d = iArr;
            n53Var.e = iArr2;
            n53Var.b = bArr2;
            n53Var.a = bArr3;
            n53Var.c = b2;
            n53Var.g = i5;
            n53Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = n53Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                m53 m53Var = n53Var.j;
                m53Var.getClass();
                m53Var.a(i5, i6);
            }
            long j4 = se1Var.b;
            int i7 = (int) (j3 - j4);
            se1Var.b = j4 + i7;
            se1Var.a -= i7;
        }
        if (ab3Var.hasSupplementalData()) {
            n08Var.K(4);
            tz0 e2 = e(tz0Var, se1Var.b, n08Var.a, 4);
            int E = n08Var.E();
            se1Var.b += 4;
            se1Var.a -= 4;
            ab3Var.c(E);
            tz0 d = d(e2, se1Var.b, ab3Var.c, E);
            se1Var.b += E;
            int i8 = se1Var.a - E;
            se1Var.a = i8;
            ByteBuffer byteBuffer = ab3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                ab3Var.f.clear();
            } else {
                ab3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, se1Var.b, ab3Var.f, se1Var.a);
        }
        ab3Var.c(se1Var.a);
        return d(tz0Var, se1Var.b, ab3Var.c, se1Var.a);
    }

    public final void a(tz0 tz0Var) {
        if (((nk) tz0Var.c) == null) {
            return;
        }
        oz6 oz6Var = this.a;
        synchronized (oz6Var) {
            ((md3) oz6Var.d).c.z(tz0Var);
            tz0 tz0Var2 = tz0Var;
            while (tz0Var2 != null) {
                nk nkVar = (nk) tz0Var2.c;
                nkVar.getClass();
                oz6Var.d0(nkVar);
                tz0Var2 = (tz0) tz0Var2.d;
                if (tz0Var2 == null || ((nk) tz0Var2.c) == null) {
                    tz0Var2 = null;
                }
            }
        }
        tz0Var.c = null;
        tz0Var.d = null;
    }

    public final void b(long j) {
        tz0 tz0Var;
        if (j != -1) {
            while (true) {
                tz0Var = this.d;
                if (j < tz0Var.b) {
                    break;
                }
                oz6 oz6Var = this.a;
                nk nkVar = (nk) tz0Var.c;
                synchronized (oz6Var) {
                    ((md3) oz6Var.d).c.y(nkVar);
                    oz6Var.d0(nkVar);
                }
                tz0 tz0Var2 = this.d;
                tz0Var2.c = null;
                tz0Var2.d = null;
                this.d = (tz0) tz0Var2.d;
            }
            if (this.e.a < tz0Var.a) {
                this.e = tz0Var;
            }
        }
    }

    public final int c(int i) {
        nk a;
        tz0 tz0Var = this.f;
        if (((nk) tz0Var.c) == null) {
            oz6 oz6Var = this.a;
            synchronized (oz6Var) {
                a = ((md3) oz6Var.d).c.a();
                ((HashMap) oz6Var.b).put(a, (ti8) oz6Var.c);
                ld3 ld3Var = (ld3) ((md3) oz6Var.d).o.get((ti8) oz6Var.c);
                if (ld3Var != null) {
                    ld3Var.a();
                }
            }
            tz0 tz0Var2 = new tz0(this.f.b, this.b);
            tz0Var.c = a;
            tz0Var.d = tz0Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
