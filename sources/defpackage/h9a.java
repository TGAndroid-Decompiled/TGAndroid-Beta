package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class h9a {
    public final re3 a;
    public final int b;
    public final jd8 c;
    public q01 d;
    public q01 e;
    public q01 f;
    public long g;

    public h9a(re3 re3Var) {
        this.a = re3Var;
        synchronized (re3Var) {
            ((ug3) re3Var.d).c.getClass();
        }
        this.b = 65536;
        this.c = new jd8(32);
        q01 q01Var = new q01(0L, 65536);
        this.d = q01Var;
        this.e = q01Var;
        this.f = q01Var;
    }

    public static q01 d(q01 q01Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= q01Var.b) {
            q01Var = (q01) q01Var.d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (q01Var.b - j));
            ik ikVar = (ik) q01Var.c;
            byteBuffer.put(ikVar.a, ((int) (j - q01Var.a)) + ikVar.b, min);
            i -= min;
            j += min;
            if (j == q01Var.b) {
                q01Var = (q01) q01Var.d;
            }
        }
        return q01Var;
    }

    public static q01 e(q01 q01Var, long j, byte[] bArr, int i) {
        while (j >= q01Var.b) {
            q01Var = (q01) q01Var.d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (q01Var.b - j));
            ik ikVar = (ik) q01Var.c;
            System.arraycopy(ikVar.a, ((int) (j - q01Var.a)) + ikVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == q01Var.b) {
                q01Var = (q01) q01Var.d;
            }
        }
        return q01Var;
    }

    public static q01 f(q01 q01Var, xd3 xd3Var, xf1 xf1Var, jd8 jd8Var) {
        boolean z;
        if (xd3Var.getFlag(1073741824)) {
            long j = xf1Var.b;
            int i = 1;
            jd8Var.K(1);
            q01 e = e(q01Var, j, jd8Var.a, 1);
            long j2 = j + 1;
            byte b = jd8Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            e83 e83Var = xd3Var.b;
            byte[] bArr = e83Var.a;
            if (bArr == null) {
                e83Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            q01Var = e(e, j2, e83Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                jd8Var.K(2);
                q01Var = e(q01Var, j3, jd8Var.a, 2);
                j3 += 2;
                i = jd8Var.H();
            }
            int[] iArr = e83Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = e83Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                jd8Var.K(i3);
                q01Var = e(q01Var, j3, jd8Var.a, i3);
                j3 += i3;
                jd8Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = jd8Var.H();
                    iArr2[i4] = jd8Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = xf1Var.a - ((int) (j3 - xf1Var.b));
            }
            qkc qkcVar = (qkc) xf1Var.c;
            String str = ovc.a;
            byte[] bArr2 = qkcVar.b;
            byte[] bArr3 = e83Var.a;
            byte b2 = qkcVar.a;
            int i5 = qkcVar.c;
            int i6 = qkcVar.d;
            e83Var.f = i;
            e83Var.d = iArr;
            e83Var.e = iArr2;
            e83Var.b = bArr2;
            e83Var.a = bArr3;
            e83Var.c = b2;
            e83Var.g = i5;
            e83Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = e83Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                d83 d83Var = e83Var.j;
                d83Var.getClass();
                d83Var.a(i5, i6);
            }
            long j4 = xf1Var.b;
            int i7 = (int) (j3 - j4);
            xf1Var.b = j4 + i7;
            xf1Var.a -= i7;
        }
        if (xd3Var.hasSupplementalData()) {
            jd8Var.K(4);
            q01 e2 = e(q01Var, xf1Var.b, jd8Var.a, 4);
            int E = jd8Var.E();
            xf1Var.b += 4;
            xf1Var.a -= 4;
            xd3Var.c(E);
            q01 d = d(e2, xf1Var.b, xd3Var.c, E);
            xf1Var.b += E;
            int i8 = xf1Var.a - E;
            xf1Var.a = i8;
            ByteBuffer byteBuffer = xd3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                xd3Var.f.clear();
            } else {
                xd3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, xf1Var.b, xd3Var.f, xf1Var.a);
        }
        xd3Var.c(xf1Var.a);
        return d(q01Var, xf1Var.b, xd3Var.c, xf1Var.a);
    }

    public final void a(q01 q01Var) {
        if (((ik) q01Var.c) == null) {
            return;
        }
        re3 re3Var = this.a;
        synchronized (re3Var) {
            ((ug3) re3Var.d).c.z(q01Var);
            q01 q01Var2 = q01Var;
            while (q01Var2 != null) {
                ik ikVar = (ik) q01Var2.c;
                ikVar.getClass();
                re3Var.B(ikVar);
                q01Var2 = (q01) q01Var2.d;
                if (q01Var2 == null || ((ik) q01Var2.c) == null) {
                    q01Var2 = null;
                }
            }
        }
        q01Var.c = null;
        q01Var.d = null;
    }

    public final void b(long j) {
        q01 q01Var;
        if (j != -1) {
            while (true) {
                q01Var = this.d;
                if (j < q01Var.b) {
                    break;
                }
                re3 re3Var = this.a;
                ik ikVar = (ik) q01Var.c;
                synchronized (re3Var) {
                    ((ug3) re3Var.d).c.y(ikVar);
                    re3Var.B(ikVar);
                }
                q01 q01Var2 = this.d;
                q01Var2.c = null;
                q01Var2.d = null;
                this.d = (q01) q01Var2.d;
            }
            if (this.e.a < q01Var.a) {
                this.e = q01Var;
            }
        }
    }

    public final int c(int i) {
        ik a;
        q01 q01Var = this.f;
        if (((ik) q01Var.c) == null) {
            re3 re3Var = this.a;
            synchronized (re3Var) {
                a = ((ug3) re3Var.d).c.a();
                ((HashMap) re3Var.b).put(a, (wv8) re3Var.c);
                tg3 tg3Var = (tg3) ((ug3) re3Var.d).p.get((wv8) re3Var.c);
                if (tg3Var != null) {
                    tg3Var.a();
                }
            }
            q01 q01Var2 = new q01(this.f.b, this.b);
            q01Var.c = a;
            q01Var.d = q01Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
