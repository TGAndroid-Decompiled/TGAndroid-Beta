package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class n3a {
    public final ue3 a;
    public final int b;
    public final m88 c;
    public yz0 d;
    public yz0 e;
    public yz0 f;
    public long g;

    public n3a(ue3 ue3Var) {
        this.a = ue3Var;
        synchronized (ue3Var) {
            lg0 lg0Var = ((we3) ue3Var.d).c;
        }
        this.b = 65536;
        this.c = new m88(32);
        yz0 yz0Var = new yz0(0L, 65536);
        this.d = yz0Var;
        this.e = yz0Var;
        this.f = yz0Var;
    }

    public static yz0 d(yz0 yz0Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= yz0Var.b) {
            yz0Var = (yz0) yz0Var.d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (yz0Var.b - j));
            hk hkVar = (hk) yz0Var.c;
            byteBuffer.put(hkVar.a, ((int) (j - yz0Var.a)) + hkVar.b, min);
            i -= min;
            j += min;
            if (j == yz0Var.b) {
                yz0Var = (yz0) yz0Var.d;
            }
        }
        return yz0Var;
    }

    public static yz0 e(yz0 yz0Var, long j, byte[] bArr, int i) {
        while (j >= yz0Var.b) {
            yz0Var = (yz0) yz0Var.d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (yz0Var.b - j));
            hk hkVar = (hk) yz0Var.c;
            System.arraycopy(hkVar.a, ((int) (j - yz0Var.a)) + hkVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == yz0Var.b) {
                yz0Var = (yz0) yz0Var.d;
            }
        }
        return yz0Var;
    }

    public static yz0 f(yz0 yz0Var, ic3 ic3Var, cf1 cf1Var, m88 m88Var) {
        boolean z;
        if (ic3Var.getFlag(1073741824)) {
            long j = cf1Var.b;
            int i = 1;
            m88Var.K(1);
            yz0 e = e(yz0Var, j, m88Var.a, 1);
            long j2 = j + 1;
            byte b = m88Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            w63 w63Var = ic3Var.b;
            byte[] bArr = w63Var.a;
            if (bArr == null) {
                w63Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            yz0Var = e(e, j2, w63Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                m88Var.K(2);
                yz0Var = e(yz0Var, j3, m88Var.a, 2);
                j3 += 2;
                i = m88Var.H();
            }
            int[] iArr = w63Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = w63Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                m88Var.K(i3);
                yz0Var = e(yz0Var, j3, m88Var.a, i3);
                j3 += i3;
                m88Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = m88Var.H();
                    iArr2[i4] = m88Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = cf1Var.a - ((int) (j3 - cf1Var.b));
            }
            vec vecVar = (vec) cf1Var.c;
            String str = spc.a;
            byte[] bArr2 = vecVar.b;
            byte[] bArr3 = w63Var.a;
            byte b2 = vecVar.a;
            int i5 = vecVar.c;
            int i6 = vecVar.d;
            w63Var.f = i;
            w63Var.d = iArr;
            w63Var.e = iArr2;
            w63Var.b = bArr2;
            w63Var.a = bArr3;
            w63Var.c = b2;
            w63Var.g = i5;
            w63Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = w63Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                v63 v63Var = w63Var.j;
                v63Var.getClass();
                v63Var.a(i5, i6);
            }
            long j4 = cf1Var.b;
            int i7 = (int) (j3 - j4);
            cf1Var.b = j4 + i7;
            cf1Var.a -= i7;
        }
        if (ic3Var.hasSupplementalData()) {
            m88Var.K(4);
            yz0 e2 = e(yz0Var, cf1Var.b, m88Var.a, 4);
            int E = m88Var.E();
            cf1Var.b += 4;
            cf1Var.a -= 4;
            ic3Var.c(E);
            yz0 d = d(e2, cf1Var.b, ic3Var.c, E);
            cf1Var.b += E;
            int i8 = cf1Var.a - E;
            cf1Var.a = i8;
            ByteBuffer byteBuffer = ic3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                ic3Var.f.clear();
            } else {
                ic3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, cf1Var.b, ic3Var.f, cf1Var.a);
        }
        ic3Var.c(cf1Var.a);
        return d(yz0Var, cf1Var.b, ic3Var.c, cf1Var.a);
    }

    public final void a(yz0 yz0Var) {
        if (((hk) yz0Var.c) == null) {
            return;
        }
        ue3 ue3Var = this.a;
        synchronized (ue3Var) {
            ((we3) ue3Var.d).c.z(yz0Var);
            yz0 yz0Var2 = yz0Var;
            while (yz0Var2 != null) {
                hk hkVar = (hk) yz0Var2.c;
                hkVar.getClass();
                ue3Var.C(hkVar);
                yz0Var2 = (yz0) yz0Var2.d;
                if (yz0Var2 == null || ((hk) yz0Var2.c) == null) {
                    yz0Var2 = null;
                }
            }
        }
        yz0Var.c = null;
        yz0Var.d = null;
    }

    public final void b(long j) {
        yz0 yz0Var;
        if (j != -1) {
            while (true) {
                yz0Var = this.d;
                if (j < yz0Var.b) {
                    break;
                }
                ue3 ue3Var = this.a;
                hk hkVar = (hk) yz0Var.c;
                synchronized (ue3Var) {
                    ((we3) ue3Var.d).c.y(hkVar);
                    ue3Var.C(hkVar);
                }
                yz0 yz0Var2 = this.d;
                yz0Var2.c = null;
                yz0Var2.d = null;
                this.d = (yz0) yz0Var2.d;
            }
            if (this.e.a < yz0Var.a) {
                this.e = yz0Var;
            }
        }
    }

    public final int c(int i) {
        hk a;
        yz0 yz0Var = this.f;
        if (((hk) yz0Var.c) == null) {
            ue3 ue3Var = this.a;
            synchronized (ue3Var) {
                a = ((we3) ue3Var.d).c.a();
                ((HashMap) ue3Var.b).put(a, (vq8) ue3Var.c);
                ve3 ve3Var = (ve3) ((we3) ue3Var.d).o.get((vq8) ue3Var.c);
                if (ve3Var != null) {
                    ve3Var.a();
                }
            }
            yz0 yz0Var2 = new yz0(this.f.b, this.b);
            yz0Var.c = a;
            yz0Var.d = yz0Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
