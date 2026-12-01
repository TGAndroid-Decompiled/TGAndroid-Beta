package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
public final class ic3 implements l94 {
    public final f83 b;
    public final long c;
    public long d;
    public int f;
    public int h;
    public byte[] e = new byte[65536];
    public final byte[] a = new byte[4096];

    static {
        jw6.a("media3.extractor");
    }

    public ic3(f83 f83Var, long j, long j2) {
        this.b = f83Var;
        this.d = j;
        this.c = j2;
    }

    public final boolean a(int i, boolean z) {
        f(i);
        int i2 = this.h - this.f;
        while (i2 < i) {
            ic3 ic3Var = this;
            int i3 = i;
            boolean z2 = z;
            i2 = ic3Var.i(this.e, this.f, i3, i2, z2);
            if (i2 == -1) {
                return false;
            }
            ic3Var.h = ic3Var.f + i2;
            this = ic3Var;
            i = i3;
            z = z2;
        }
        this.f += i;
        return true;
    }

    @Override
    public final void b(int i, int i2, byte[] bArr) {
        d(bArr, i, i2, false);
    }

    @Override
    public final boolean c(byte[] bArr, int i, int i2, boolean z) {
        int min;
        int i3 = this.h;
        if (i3 == 0) {
            min = 0;
        } else {
            min = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, min);
            m(min);
        }
        int i4 = min;
        while (i4 < i2 && i4 != -1) {
            i4 = i(bArr, i, i2, i4, z);
        }
        if (i4 != -1) {
            this.d += i4;
        }
        if (i4 == -1) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        if (!a(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    @Override
    public final long e() {
        return this.d + this.f;
    }

    public final void f(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, mhc.i(bArr.length << 1, 65536 + i2, i2 + 524288));
        }
    }

    @Override
    public final void g(int i) {
        a(i, false);
    }

    @Override
    public final long getLength() {
        return this.c;
    }

    @Override
    public final long getPosition() {
        return this.d;
    }

    public final int h(int i, int i2, byte[] bArr) {
        ic3 ic3Var;
        int min;
        f(i2);
        int i3 = this.h;
        int i4 = this.f;
        int i5 = i3 - i4;
        if (i5 == 0) {
            ic3Var = this;
            min = ic3Var.i(this.e, i4, i2, 0, true);
            if (min == -1) {
                return -1;
            }
            ic3Var.h += min;
        } else {
            ic3Var = this;
            min = Math.min(i2, i5);
        }
        System.arraycopy(ic3Var.e, ic3Var.f, bArr, i, min);
        ic3Var.f += min;
        return min;
    }

    public final int i(byte[] bArr, int i, int i2, int i3, boolean z) {
        if (!Thread.interrupted()) {
            int read = this.b.read(bArr, i + i3, i2 - i3);
            if (read == -1) {
                if (i3 == 0 && z) {
                    return -1;
                }
                throw new EOFException();
            }
            return i3 + read;
        }
        throw new InterruptedIOException();
    }

    public final int j(int i) {
        ic3 ic3Var;
        int min = Math.min(this.h, i);
        m(min);
        if (min == 0) {
            byte[] bArr = this.a;
            ic3Var = this;
            min = ic3Var.i(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            ic3Var = this;
        }
        if (min != -1) {
            ic3Var.d += min;
        }
        return min;
    }

    @Override
    public final void k() {
        this.f = 0;
    }

    public final boolean l(int i, boolean z) {
        int min = Math.min(this.h, i);
        m(min);
        int i2 = min;
        while (i2 < i && i2 != -1) {
            byte[] bArr = this.a;
            i2 = i(bArr, -i2, Math.min(i, bArr.length + i2), i2, z);
        }
        if (i2 != -1) {
            this.d += i2;
        }
        if (i2 != -1) {
            return true;
        }
        return false;
    }

    public final void m(int i) {
        byte[] bArr;
        int i2 = this.h - i;
        this.h = i2;
        this.f = 0;
        byte[] bArr2 = this.e;
        if (i2 < bArr2.length - 524288) {
            bArr = new byte[65536 + i2];
        } else {
            bArr = bArr2;
        }
        System.arraycopy(bArr2, i, bArr, 0, i2);
        this.e = bArr;
    }

    @Override
    public final void n(int i) {
        l(i, false);
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        ic3 ic3Var;
        int i3 = this.h;
        int i4 = 0;
        if (i3 != 0) {
            int min = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, min);
            m(min);
            i4 = min;
        }
        if (i4 == 0) {
            ic3Var = this;
            i4 = ic3Var.i(bArr, i, i2, 0, true);
        } else {
            ic3Var = this;
        }
        if (i4 != -1) {
            ic3Var.d += i4;
        }
        return i4;
    }

    @Override
    public final void readFully(byte[] bArr, int i, int i2) {
        c(bArr, i, i2, false);
    }
}
