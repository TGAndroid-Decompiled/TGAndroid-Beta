package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class r0a {
    public final j37 a;
    public final int b;
    public final z58 c;
    public c01 d;
    public c01 e;
    public c01 f;
    public long g;

    public r0a(j37 j37Var) {
        this.a = j37Var;
        synchronized (j37Var) {
            kg0 kg0Var = ((oe3) j37Var.d).c;
        }
        this.b = 65536;
        this.c = new z58(32);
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

    public static c01 f(c01 c01Var, bc3 bc3Var, df1 df1Var, z58 z58Var) {
        boolean z;
        if (bc3Var.getFlag(1073741824)) {
            long j = df1Var.b;
            int i = 1;
            z58Var.K(1);
            c01 e = e(c01Var, j, z58Var.a, 1);
            long j2 = j + 1;
            byte b = z58Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            p63 p63Var = bc3Var.b;
            byte[] bArr = p63Var.a;
            if (bArr == null) {
                p63Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            c01Var = e(e, j2, p63Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                z58Var.K(2);
                c01Var = e(c01Var, j3, z58Var.a, 2);
                j3 += 2;
                i = z58Var.H();
            }
            int[] iArr = p63Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = p63Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                z58Var.K(i3);
                c01Var = e(c01Var, j3, z58Var.a, i3);
                j3 += i3;
                z58Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = z58Var.H();
                    iArr2[i4] = z58Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = df1Var.a - ((int) (j3 - df1Var.b));
            }
            iac iacVar = (iac) df1Var.c;
            String str = wkc.a;
            byte[] bArr2 = iacVar.b;
            byte[] bArr3 = p63Var.a;
            byte b2 = iacVar.a;
            int i5 = iacVar.c;
            int i6 = iacVar.d;
            p63Var.f = i;
            p63Var.d = iArr;
            p63Var.e = iArr2;
            p63Var.b = bArr2;
            p63Var.a = bArr3;
            p63Var.c = b2;
            p63Var.g = i5;
            p63Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = p63Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                o63 o63Var = p63Var.j;
                o63Var.getClass();
                o63Var.a(i5, i6);
            }
            long j4 = df1Var.b;
            int i7 = (int) (j3 - j4);
            df1Var.b = j4 + i7;
            df1Var.a -= i7;
        }
        if (bc3Var.hasSupplementalData()) {
            z58Var.K(4);
            c01 e2 = e(c01Var, df1Var.b, z58Var.a, 4);
            int E = z58Var.E();
            df1Var.b += 4;
            df1Var.a -= 4;
            bc3Var.b(E);
            c01 d = d(e2, df1Var.b, bc3Var.c, E);
            df1Var.b += E;
            int i8 = df1Var.a - E;
            df1Var.a = i8;
            ByteBuffer byteBuffer = bc3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                bc3Var.f.clear();
            } else {
                bc3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, df1Var.b, bc3Var.f, df1Var.a);
        }
        bc3Var.b(df1Var.a);
        return d(c01Var, df1Var.b, bc3Var.c, df1Var.a);
    }

    public final void a(c01 c01Var) {
        if (((hk) c01Var.c) == null) {
            return;
        }
        j37 j37Var = this.a;
        synchronized (j37Var) {
            ((oe3) j37Var.d).c.z(c01Var);
            c01 c01Var2 = c01Var;
            while (c01Var2 != null) {
                hk hkVar = (hk) c01Var2.c;
                hkVar.getClass();
                j37Var.j0(hkVar);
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
                j37 j37Var = this.a;
                hk hkVar = (hk) c01Var.c;
                synchronized (j37Var) {
                    ((oe3) j37Var.d).c.y(hkVar);
                    j37Var.j0(hkVar);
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
            j37 j37Var = this.a;
            synchronized (j37Var) {
                a = ((oe3) j37Var.d).c.a();
                ((HashMap) j37Var.b).put(a, (jo8) j37Var.c);
                ne3 ne3Var = (ne3) ((oe3) j37Var.d).o.get((jo8) j37Var.c);
                if (ne3Var != null) {
                    ne3Var.a();
                }
            }
            c01 c01Var2 = new c01(this.f.b, this.b);
            c01Var.c = a;
            c01Var.d = c01Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
