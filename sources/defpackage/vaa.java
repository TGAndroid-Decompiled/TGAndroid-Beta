package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class vaa {
    public final b73 a;
    public final int b;
    public final ye8 c;
    public q11 d;
    public q11 e;
    public q11 f;
    public long g;

    public vaa(b73 b73Var) {
        this.a = b73Var;
        synchronized (b73Var) {
            ((yh3) b73Var.d).c.getClass();
        }
        this.b = 65536;
        this.c = new ye8(32);
        q11 q11Var = new q11(0L, 65536);
        this.d = q11Var;
        this.e = q11Var;
        this.f = q11Var;
    }

    public static q11 d(q11 q11Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= q11Var.b) {
            q11Var = (q11) q11Var.d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (q11Var.b - j));
            il ilVar = (il) q11Var.c;
            byteBuffer.put(ilVar.a, ((int) (j - q11Var.a)) + ilVar.b, min);
            i -= min;
            j += min;
            if (j == q11Var.b) {
                q11Var = (q11) q11Var.d;
            }
        }
        return q11Var;
    }

    public static q11 e(q11 q11Var, long j, byte[] bArr, int i) {
        while (j >= q11Var.b) {
            q11Var = (q11) q11Var.d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (q11Var.b - j));
            il ilVar = (il) q11Var.c;
            System.arraycopy(ilVar.a, ((int) (j - q11Var.a)) + ilVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == q11Var.b) {
                q11Var = (q11) q11Var.d;
            }
        }
        return q11Var;
    }

    public static q11 f(q11 q11Var, bf3 bf3Var, wg1 wg1Var, ye8 ye8Var) {
        boolean z;
        if (bf3Var.getFlag(1073741824)) {
            long j = wg1Var.b;
            int i = 1;
            ye8Var.K(1);
            q11 e = e(q11Var, j, ye8Var.a, 1);
            long j2 = j + 1;
            byte b = ye8Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            i93 i93Var = bf3Var.b;
            byte[] bArr = i93Var.a;
            if (bArr == null) {
                i93Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            q11Var = e(e, j2, i93Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                ye8Var.K(2);
                q11Var = e(q11Var, j3, ye8Var.a, 2);
                j3 += 2;
                i = ye8Var.H();
            }
            int[] iArr = i93Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = i93Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                ye8Var.K(i3);
                q11Var = e(q11Var, j3, ye8Var.a, i3);
                j3 += i3;
                ye8Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = ye8Var.H();
                    iArr2[i4] = ye8Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = wg1Var.a - ((int) (j3 - wg1Var.b));
            }
            umc umcVar = (umc) wg1Var.c;
            String str = ayc.a;
            byte[] bArr2 = umcVar.b;
            byte[] bArr3 = i93Var.a;
            byte b2 = umcVar.a;
            int i5 = umcVar.c;
            int i6 = umcVar.d;
            i93Var.f = i;
            i93Var.d = iArr;
            i93Var.e = iArr2;
            i93Var.b = bArr2;
            i93Var.a = bArr3;
            i93Var.c = b2;
            i93Var.g = i5;
            i93Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = i93Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                h93 h93Var = i93Var.j;
                h93Var.getClass();
                h93Var.a(i5, i6);
            }
            long j4 = wg1Var.b;
            int i7 = (int) (j3 - j4);
            wg1Var.b = j4 + i7;
            wg1Var.a -= i7;
        }
        if (bf3Var.hasSupplementalData()) {
            ye8Var.K(4);
            q11 e2 = e(q11Var, wg1Var.b, ye8Var.a, 4);
            int E = ye8Var.E();
            wg1Var.b += 4;
            wg1Var.a -= 4;
            bf3Var.b(E);
            q11 d = d(e2, wg1Var.b, bf3Var.c, E);
            wg1Var.b += E;
            int i8 = wg1Var.a - E;
            wg1Var.a = i8;
            ByteBuffer byteBuffer = bf3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                bf3Var.f.clear();
            } else {
                bf3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, wg1Var.b, bf3Var.f, wg1Var.a);
        }
        bf3Var.b(wg1Var.a);
        return d(q11Var, wg1Var.b, bf3Var.c, wg1Var.a);
    }

    public final void a(q11 q11Var) {
        if (((il) q11Var.c) == null) {
            return;
        }
        b73 b73Var = this.a;
        synchronized (b73Var) {
            ((yh3) b73Var.d).c.z(q11Var);
            q11 q11Var2 = q11Var;
            while (q11Var2 != null) {
                il ilVar = (il) q11Var2.c;
                ilVar.getClass();
                b73Var.z(ilVar);
                q11Var2 = (q11) q11Var2.d;
                if (q11Var2 == null || ((il) q11Var2.c) == null) {
                    q11Var2 = null;
                }
            }
        }
        q11Var.c = null;
        q11Var.d = null;
    }

    public final void b(long j) {
        q11 q11Var;
        if (j != -1) {
            while (true) {
                q11Var = this.d;
                if (j < q11Var.b) {
                    break;
                }
                b73 b73Var = this.a;
                il ilVar = (il) q11Var.c;
                synchronized (b73Var) {
                    ((yh3) b73Var.d).c.y(ilVar);
                    b73Var.z(ilVar);
                }
                q11 q11Var2 = this.d;
                q11Var2.c = null;
                q11Var2.d = null;
                this.d = (q11) q11Var2.d;
            }
            if (this.e.a < q11Var.a) {
                this.e = q11Var;
            }
        }
    }

    public final int c(int i) {
        il a;
        q11 q11Var = this.f;
        if (((il) q11Var.c) == null) {
            b73 b73Var = this.a;
            synchronized (b73Var) {
                a = ((yh3) b73Var.d).c.a();
                ((HashMap) b73Var.b).put(a, (jx8) b73Var.c);
                xh3 xh3Var = (xh3) ((yh3) b73Var.d).p.get((jx8) b73Var.c);
                if (xh3Var != null) {
                    xh3Var.a();
                }
            }
            q11 q11Var2 = new q11(this.f.b, this.b);
            q11Var.c = a;
            q11Var.d = q11Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
