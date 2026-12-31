package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
public final class ec3 implements x94 {
    public final l73 b;
    public final long c;
    public long d;
    public int f;
    public int h;
    public byte[] e = new byte[65536];
    public final byte[] a = new byte[4096];

    static {
        xw6.a("media3.extractor");
    }

    public ec3(l73 l73Var, long j, long j2) {
        this.b = l73Var;
        this.d = j;
        this.c = j2;
    }

    public final boolean a(int i, boolean z) {
        b(i);
        int i2 = this.h - this.f;
        while (i2 < i) {
            ec3 ec3Var = this;
            int i3 = i;
            boolean z2 = z;
            i2 = ec3Var.g(this.e, this.f, i3, i2, z2);
            if (i2 == -1) {
                return false;
            }
            ec3Var.h = ec3Var.f + i2;
            this = ec3Var;
            i = i3;
            z = z2;
        }
        this.f += i;
        return true;
    }

    public final void b(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, pjf.j(bArr.length << 1, 65536 + i2, i2 + 524288));
        }
    }

    @Override
    public final void c(int i, int i2, byte[] bArr) {
        f(bArr, i, i2, false);
    }

    public final int d(int i, int i2, byte[] bArr) {
        ec3 ec3Var;
        int min;
        b(i2);
        int i3 = this.h;
        int i4 = this.f;
        int i5 = i3 - i4;
        if (i5 == 0) {
            ec3Var = this;
            min = ec3Var.g(this.e, i4, i2, 0, true);
            if (min == -1) {
                return -1;
            }
            ec3Var.h += min;
        } else {
            ec3Var = this;
            min = Math.min(i2, i5);
        }
        System.arraycopy(ec3Var.e, ec3Var.f, bArr, i, min);
        ec3Var.f += min;
        return min;
    }

    @Override
    public final boolean e(byte[] bArr, int i, int i2, boolean z) {
        int min;
        int i3 = this.h;
        if (i3 == 0) {
            min = 0;
        } else {
            min = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, min);
            k(min);
        }
        int i4 = min;
        while (i4 < i2 && i4 != -1) {
            i4 = g(bArr, i, i2, i4, z);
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
    public final boolean f(byte[] bArr, int i, int i2, boolean z) {
        if (!a(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    public final int g(byte[] bArr, int i, int i2, int i3, boolean z) {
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

    @Override
    public final long getLength() {
        return this.c;
    }

    @Override
    public final long getPosition() {
        return this.d;
    }

    public final int h(int i) {
        ec3 ec3Var;
        int min = Math.min(this.h, i);
        k(min);
        if (min == 0) {
            byte[] bArr = this.a;
            ec3Var = this;
            min = ec3Var.g(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            ec3Var = this;
        }
        if (min != -1) {
            ec3Var.d += min;
        }
        return min;
    }

    @Override
    public final long i() {
        return this.d + this.f;
    }

    public final boolean j(int i, boolean z) {
        int min = Math.min(this.h, i);
        k(min);
        int i2 = min;
        while (i2 < i && i2 != -1) {
            byte[] bArr = this.a;
            i2 = g(bArr, -i2, Math.min(i, bArr.length + i2), i2, z);
        }
        if (i2 != -1) {
            this.d += i2;
        }
        if (i2 != -1) {
            return true;
        }
        return false;
    }

    public final void k(int i) {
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
    public final void l(int i) {
        a(i, false);
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        ec3 ec3Var;
        int i3 = this.h;
        int i4 = 0;
        if (i3 != 0) {
            int min = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, min);
            k(min);
            i4 = min;
        }
        if (i4 == 0) {
            ec3Var = this;
            i4 = ec3Var.g(bArr, i, i2, 0, true);
        } else {
            ec3Var = this;
        }
        if (i4 != -1) {
            ec3Var.d += i4;
        }
        return i4;
    }

    @Override
    public final void readFully(byte[] bArr, int i, int i2) {
        e(bArr, i, i2, false);
    }

    @Override
    public final void t() {
        this.f = 0;
    }

    @Override
    public final void v(int i) {
        j(i, false);
    }
}
