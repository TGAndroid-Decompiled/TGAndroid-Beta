package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class tw9 {
    public final oh2 a;
    public final int b;
    public final h48 c;
    public yz0 d;
    public yz0 e;
    public yz0 f;
    public long g;

    public tw9(oh2 oh2Var) {
        this.a = oh2Var;
        synchronized (oh2Var) {
            ((fd3) oh2Var.d).c.getClass();
        }
        this.b = 65536;
        this.c = new h48(32);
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
            vk vkVar = (vk) yz0Var.c;
            byteBuffer.put(vkVar.a, ((int) (j - yz0Var.a)) + vkVar.b, min);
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
            vk vkVar = (vk) yz0Var.c;
            System.arraycopy(vkVar.a, ((int) (j - yz0Var.a)) + vkVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == yz0Var.b) {
                yz0Var = (yz0) yz0Var.d;
            }
        }
        return yz0Var;
    }

    public static yz0 f(yz0 yz0Var, ia3 ia3Var, te1 te1Var, h48 h48Var) {
        boolean z;
        if (ia3Var.getFlag(1073741824)) {
            long j = te1Var.b;
            int i = 1;
            h48Var.K(1);
            yz0 e = e(yz0Var, j, h48Var.a, 1);
            long j2 = j + 1;
            byte b = h48Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            p43 p43Var = ia3Var.b;
            byte[] bArr = p43Var.a;
            if (bArr == null) {
                p43Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            yz0Var = e(e, j2, p43Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                h48Var.K(2);
                yz0Var = e(yz0Var, j3, h48Var.a, 2);
                j3 += 2;
                i = h48Var.H();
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
                h48Var.K(i3);
                yz0Var = e(yz0Var, j3, h48Var.a, i3);
                j3 += i3;
                h48Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = h48Var.H();
                    iArr2[i4] = h48Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = te1Var.a - ((int) (j3 - te1Var.b));
            }
            l8f l8fVar = (l8f) te1Var.c;
            String str = pjf.a;
            byte[] bArr2 = l8fVar.b;
            byte[] bArr3 = p43Var.a;
            byte b2 = l8fVar.a;
            int i5 = l8fVar.c;
            int i6 = l8fVar.d;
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
            long j4 = te1Var.b;
            int i7 = (int) (j3 - j4);
            te1Var.b = j4 + i7;
            te1Var.a -= i7;
        }
        if (ia3Var.hasSupplementalData()) {
            h48Var.K(4);
            yz0 e2 = e(yz0Var, te1Var.b, h48Var.a, 4);
            int E = h48Var.E();
            te1Var.b += 4;
            te1Var.a -= 4;
            ia3Var.b(E);
            yz0 d = d(e2, te1Var.b, ia3Var.c, E);
            te1Var.b += E;
            int i8 = te1Var.a - E;
            te1Var.a = i8;
            ByteBuffer byteBuffer = ia3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                ia3Var.f.clear();
            } else {
                ia3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, te1Var.b, ia3Var.f, te1Var.a);
        }
        ia3Var.b(te1Var.a);
        return d(yz0Var, te1Var.b, ia3Var.c, te1Var.a);
    }

    public final void a(yz0 yz0Var) {
        if (((vk) yz0Var.c) == null) {
            return;
        }
        oh2 oh2Var = this.a;
        synchronized (oh2Var) {
            ((fd3) oh2Var.d).c.z(yz0Var);
            yz0 yz0Var2 = yz0Var;
            while (yz0Var2 != null) {
                vk vkVar = (vk) yz0Var2.c;
                vkVar.getClass();
                oh2Var.H(vkVar);
                yz0Var2 = (yz0) yz0Var2.d;
                if (yz0Var2 == null || ((vk) yz0Var2.c) == null) {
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
                oh2 oh2Var = this.a;
                vk vkVar = (vk) yz0Var.c;
                synchronized (oh2Var) {
                    ((fd3) oh2Var.d).c.y(vkVar);
                    oh2Var.H(vkVar);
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
        vk a;
        yz0 yz0Var = this.f;
        if (((vk) yz0Var.c) == null) {
            oh2 oh2Var = this.a;
            synchronized (oh2Var) {
                a = ((fd3) oh2Var.d).c.a();
                ((HashMap) oh2Var.b).put(a, (sl8) oh2Var.c);
                ed3 ed3Var = (ed3) ((fd3) oh2Var.d).p.get((sl8) oh2Var.c);
                if (ed3Var != null) {
                    ed3Var.a();
                }
            }
            yz0 yz0Var2 = new yz0(this.f.b, this.b);
            yz0Var.c = a;
            yz0Var.d = yz0Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
