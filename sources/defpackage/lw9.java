package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class lw9 {
    public final wz6 a;
    public final int b;
    public final i18 c;
    public uy0 d;
    public uy0 e;
    public uy0 f;
    public long g;

    public lw9(wz6 wz6Var) {
        this.a = wz6Var;
        synchronized (wz6Var) {
            cf0 cf0Var = ((qc3) wz6Var.d).c;
        }
        this.b = 65536;
        this.c = new i18(32);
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
            nj njVar = (nj) uy0Var.c;
            byteBuffer.put(njVar.a, ((int) (j - uy0Var.a)) + njVar.b, min);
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
            nj njVar = (nj) uy0Var.c;
            System.arraycopy(njVar.a, ((int) (j - uy0Var.a)) + njVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == uy0Var.b) {
                uy0Var = (uy0) uy0Var.d;
            }
        }
        return uy0Var;
    }

    public static uy0 f(uy0 uy0Var, ea3 ea3Var, td1 td1Var, i18 i18Var) {
        boolean z;
        if (ea3Var.getFlag(1073741824)) {
            long j = td1Var.b;
            int i = 1;
            i18Var.K(1);
            uy0 e = e(uy0Var, j, i18Var.a, 1);
            long j2 = j + 1;
            byte b = i18Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            r43 r43Var = ea3Var.b;
            byte[] bArr = r43Var.a;
            if (bArr == null) {
                r43Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            uy0Var = e(e, j2, r43Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                i18Var.K(2);
                uy0Var = e(uy0Var, j3, i18Var.a, 2);
                j3 += 2;
                i = i18Var.H();
            }
            int[] iArr = r43Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = r43Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                i18Var.K(i3);
                uy0Var = e(uy0Var, j3, i18Var.a, i3);
                j3 += i3;
                i18Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = i18Var.H();
                    iArr2[i4] = i18Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = td1Var.a - ((int) (j3 - td1Var.b));
            }
            u5c u5cVar = (u5c) td1Var.c;
            String str = egc.a;
            byte[] bArr2 = u5cVar.b;
            byte[] bArr3 = r43Var.a;
            byte b2 = u5cVar.a;
            int i5 = u5cVar.c;
            int i6 = u5cVar.d;
            r43Var.f = i;
            r43Var.d = iArr;
            r43Var.e = iArr2;
            r43Var.b = bArr2;
            r43Var.a = bArr3;
            r43Var.c = b2;
            r43Var.g = i5;
            r43Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = r43Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                q43 q43Var = r43Var.j;
                q43Var.getClass();
                q43Var.a(i5, i6);
            }
            long j4 = td1Var.b;
            int i7 = (int) (j3 - j4);
            td1Var.b = j4 + i7;
            td1Var.a -= i7;
        }
        if (ea3Var.hasSupplementalData()) {
            i18Var.K(4);
            uy0 e2 = e(uy0Var, td1Var.b, i18Var.a, 4);
            int E = i18Var.E();
            td1Var.b += 4;
            td1Var.a -= 4;
            ea3Var.c(E);
            uy0 d = d(e2, td1Var.b, ea3Var.c, E);
            td1Var.b += E;
            int i8 = td1Var.a - E;
            td1Var.a = i8;
            ByteBuffer byteBuffer = ea3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                ea3Var.f.clear();
            } else {
                ea3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, td1Var.b, ea3Var.f, td1Var.a);
        }
        ea3Var.c(td1Var.a);
        return d(uy0Var, td1Var.b, ea3Var.c, td1Var.a);
    }

    public final void a(uy0 uy0Var) {
        if (((nj) uy0Var.c) == null) {
            return;
        }
        wz6 wz6Var = this.a;
        synchronized (wz6Var) {
            ((qc3) wz6Var.d).c.z(uy0Var);
            uy0 uy0Var2 = uy0Var;
            while (uy0Var2 != null) {
                nj njVar = (nj) uy0Var2.c;
                njVar.getClass();
                wz6Var.d0(njVar);
                uy0Var2 = (uy0) uy0Var2.d;
                if (uy0Var2 == null || ((nj) uy0Var2.c) == null) {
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
                wz6 wz6Var = this.a;
                nj njVar = (nj) uy0Var.c;
                synchronized (wz6Var) {
                    ((qc3) wz6Var.d).c.y(njVar);
                    wz6Var.d0(njVar);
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
        nj a;
        uy0 uy0Var = this.f;
        if (((nj) uy0Var.c) == null) {
            wz6 wz6Var = this.a;
            synchronized (wz6Var) {
                a = ((qc3) wz6Var.d).c.a();
                ((HashMap) wz6Var.b).put(a, (sj8) wz6Var.c);
                pc3 pc3Var = (pc3) ((qc3) wz6Var.d).o.get((sj8) wz6Var.c);
                if (pc3Var != null) {
                    pc3Var.a();
                }
            }
            uy0 uy0Var2 = new uy0(this.f.b, this.b);
            uy0Var.c = a;
            uy0Var.d = uy0Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
