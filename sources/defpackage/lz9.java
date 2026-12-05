package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class lz9 {
    public final z17 a;
    public final int b;
    public final l48 c;
    public sz0 d;
    public sz0 e;
    public sz0 f;
    public long g;

    public lz9(z17 z17Var) {
        this.a = z17Var;
        synchronized (z17Var) {
            ag0 ag0Var = ((de3) z17Var.d).c;
        }
        this.b = 65536;
        this.c = new l48(32);
        sz0 sz0Var = new sz0(0L, 65536);
        this.d = sz0Var;
        this.e = sz0Var;
        this.f = sz0Var;
    }

    public static sz0 d(sz0 sz0Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= sz0Var.b) {
            sz0Var = (sz0) sz0Var.d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (sz0Var.b - j));
            vj vjVar = (vj) sz0Var.c;
            byteBuffer.put(vjVar.a, ((int) (j - sz0Var.a)) + vjVar.b, min);
            i -= min;
            j += min;
            if (j == sz0Var.b) {
                sz0Var = (sz0) sz0Var.d;
            }
        }
        return sz0Var;
    }

    public static sz0 e(sz0 sz0Var, long j, byte[] bArr, int i) {
        while (j >= sz0Var.b) {
            sz0Var = (sz0) sz0Var.d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (sz0Var.b - j));
            vj vjVar = (vj) sz0Var.c;
            System.arraycopy(vjVar.a, ((int) (j - sz0Var.a)) + vjVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == sz0Var.b) {
                sz0Var = (sz0) sz0Var.d;
            }
        }
        return sz0Var;
    }

    public static sz0 f(sz0 sz0Var, rb3 rb3Var, te1 te1Var, l48 l48Var) {
        boolean z;
        if (rb3Var.getFlag(1073741824)) {
            long j = te1Var.b;
            int i = 1;
            l48Var.K(1);
            sz0 e = e(sz0Var, j, l48Var.a, 1);
            long j2 = j + 1;
            byte b = l48Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            f63 f63Var = rb3Var.b;
            byte[] bArr = f63Var.a;
            if (bArr == null) {
                f63Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            sz0Var = e(e, j2, f63Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                l48Var.K(2);
                sz0Var = e(sz0Var, j3, l48Var.a, 2);
                j3 += 2;
                i = l48Var.H();
            }
            int[] iArr = f63Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = f63Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                l48Var.K(i3);
                sz0Var = e(sz0Var, j3, l48Var.a, i3);
                j3 += i3;
                l48Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = l48Var.H();
                    iArr2[i4] = l48Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = te1Var.a - ((int) (j3 - te1Var.b));
            }
            i9c i9cVar = (i9c) te1Var.c;
            String str = wjc.a;
            byte[] bArr2 = i9cVar.b;
            byte[] bArr3 = f63Var.a;
            byte b2 = i9cVar.a;
            int i5 = i9cVar.c;
            int i6 = i9cVar.d;
            f63Var.f = i;
            f63Var.d = iArr;
            f63Var.e = iArr2;
            f63Var.b = bArr2;
            f63Var.a = bArr3;
            f63Var.c = b2;
            f63Var.g = i5;
            f63Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = f63Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                e63 e63Var = f63Var.j;
                e63Var.getClass();
                e63Var.a(i5, i6);
            }
            long j4 = te1Var.b;
            int i7 = (int) (j3 - j4);
            te1Var.b = j4 + i7;
            te1Var.a -= i7;
        }
        if (rb3Var.hasSupplementalData()) {
            l48Var.K(4);
            sz0 e2 = e(sz0Var, te1Var.b, l48Var.a, 4);
            int E = l48Var.E();
            te1Var.b += 4;
            te1Var.a -= 4;
            rb3Var.b(E);
            sz0 d = d(e2, te1Var.b, rb3Var.c, E);
            te1Var.b += E;
            int i8 = te1Var.a - E;
            te1Var.a = i8;
            ByteBuffer byteBuffer = rb3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                rb3Var.f.clear();
            } else {
                rb3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, te1Var.b, rb3Var.f, te1Var.a);
        }
        rb3Var.b(te1Var.a);
        return d(sz0Var, te1Var.b, rb3Var.c, te1Var.a);
    }

    public final void a(sz0 sz0Var) {
        if (((vj) sz0Var.c) == null) {
            return;
        }
        z17 z17Var = this.a;
        synchronized (z17Var) {
            ((de3) z17Var.d).c.z(sz0Var);
            sz0 sz0Var2 = sz0Var;
            while (sz0Var2 != null) {
                vj vjVar = (vj) sz0Var2.c;
                vjVar.getClass();
                z17Var.i0(vjVar);
                sz0Var2 = (sz0) sz0Var2.d;
                if (sz0Var2 == null || ((vj) sz0Var2.c) == null) {
                    sz0Var2 = null;
                }
            }
        }
        sz0Var.c = null;
        sz0Var.d = null;
    }

    public final void b(long j) {
        sz0 sz0Var;
        if (j != -1) {
            while (true) {
                sz0Var = this.d;
                if (j < sz0Var.b) {
                    break;
                }
                z17 z17Var = this.a;
                vj vjVar = (vj) sz0Var.c;
                synchronized (z17Var) {
                    ((de3) z17Var.d).c.y(vjVar);
                    z17Var.i0(vjVar);
                }
                sz0 sz0Var2 = this.d;
                sz0Var2.c = null;
                sz0Var2.d = null;
                this.d = (sz0) sz0Var2.d;
            }
            if (this.e.a < sz0Var.a) {
                this.e = sz0Var;
            }
        }
    }

    public final int c(int i) {
        vj a;
        sz0 sz0Var = this.f;
        if (((vj) sz0Var.c) == null) {
            z17 z17Var = this.a;
            synchronized (z17Var) {
                a = ((de3) z17Var.d).c.a();
                ((HashMap) z17Var.b).put(a, (vm8) z17Var.c);
                ce3 ce3Var = (ce3) ((de3) z17Var.d).o.get((vm8) z17Var.c);
                if (ce3Var != null) {
                    ce3Var.a();
                }
            }
            sz0 sz0Var2 = new sz0(this.f.b, this.b);
            sz0Var.c = a;
            sz0Var.d = sz0Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
