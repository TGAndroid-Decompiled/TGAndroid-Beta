package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class tqa implements p20 {
    public float b;
    public float c;
    public l20 d;
    public l20 e;
    public l20 f;
    public l20 g;
    public boolean h;
    public sqa i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override
    public final boolean a() {
        boolean z;
        if (this.n) {
            sqa sqaVar = this.i;
            if (sqaVar != null) {
                if (sqaVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                yye.p(z);
                if (sqaVar.i.o() * sqaVar.k * sqaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer b() {
        boolean z;
        sqa sqaVar = this.i;
        if (sqaVar != null) {
            qqa qqaVar = sqaVar.i;
            int i = sqaVar.b;
            boolean z2 = true;
            if (sqaVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            yye.p(z);
            int o = qqaVar.o() * sqaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                if (sqaVar.k < 0) {
                    z2 = false;
                }
                yye.p(z2);
                int min = Math.min(byteBuffer.remaining() / (qqaVar.o() * i), sqaVar.k);
                qqaVar.b(min, byteBuffer);
                sqaVar.k -= min;
                System.arraycopy(qqaVar.h(), min * i, qqaVar.h(), 0, sqaVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = p20.a;
        return byteBuffer2;
    }

    @Override
    public final void c(n20 n20Var) {
        boolean z;
        if (isActive()) {
            l20 l20Var = this.d;
            this.f = l20Var;
            l20 l20Var2 = this.e;
            this.g = l20Var2;
            if (this.h) {
                int i = l20Var.a;
                int i2 = l20Var.b;
                float f = this.b;
                float f2 = this.c;
                int i3 = l20Var2.a;
                if (l20Var.c == 4) {
                    z = true;
                } else {
                    z = false;
                }
                this.i = new sqa(i, i2, f, f2, i3, z);
            } else {
                sqa sqaVar = this.i;
                if (sqaVar != null) {
                    sqaVar.j = 0;
                    sqaVar.k = 0;
                    sqaVar.l = 0;
                    sqaVar.m = 0;
                    sqaVar.n = 0;
                    sqaVar.o = 0;
                    sqaVar.p = 0;
                    sqaVar.q = 0.0d;
                    sqaVar.i.flush();
                }
            }
        }
        this.k = p20.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override
    public final void d(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        sqa sqaVar = this.i;
        sqaVar.getClass();
        this.l += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = sqaVar.b;
        qqa qqaVar = sqaVar.i;
        int o = remaining / (qqaVar.o() * i);
        qqaVar.p(o);
        qqaVar.a(remaining, byteBuffer);
        sqaVar.j += o;
        sqaVar.b();
    }

    @Override
    public final l20 e(l20 l20Var) {
        int i = l20Var.c;
        if (i != 2 && i != 4) {
            throw new o20(l20Var);
        }
        int i2 = l20Var.a;
        this.d = l20Var;
        l20 l20Var2 = new l20(i2, l20Var.b, i);
        this.e = l20Var2;
        this.h = true;
        return l20Var2;
    }

    @Override
    public final void f() {
        int i;
        sqa sqaVar = this.i;
        if (sqaVar != null) {
            int i2 = sqaVar.j;
            float f = sqaVar.c;
            float f2 = sqaVar.d;
            int i3 = sqaVar.k + ((int) (((((((i2 - i) / (f / f2)) + sqaVar.o) + sqaVar.q) + sqaVar.l) / (sqaVar.e * f2)) + 0.5d));
            sqaVar.q = 0.0d;
            qqa qqaVar = sqaVar.i;
            int i4 = sqaVar.h << 1;
            qqaVar.p(i2 + i4);
            qqaVar.c(i2 * sqaVar.b, i4);
            sqaVar.j += i4;
            sqaVar.b();
            if (sqaVar.k > i3) {
                sqaVar.k = Math.max(i3, 0);
            }
            sqaVar.j = 0;
            sqaVar.o = 0;
            sqaVar.l = 0;
        }
        this.n = true;
    }

    @Override
    public final long g(long j) {
        if (this.m >= 1024) {
            long j2 = this.l;
            sqa sqaVar = this.i;
            sqaVar.getClass();
            long o = j2 - (sqaVar.i.o() * (sqaVar.j * sqaVar.b));
            int i = this.g.a;
            int i2 = this.f.a;
            long j3 = this.m;
            if (i == i2) {
                return xec.b0(j, j3, o, RoundingMode.DOWN);
            }
            return xec.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
        }
        return (long) (j / this.b);
    }

    @Override
    public final boolean isActive() {
        if (this.e.a != -1) {
            if (Math.abs(this.b - 1.0f) >= 1.0E-4f || Math.abs(this.c - 1.0f) >= 1.0E-4f || this.e.a != this.d.a) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void reset() {
        this.b = 1.0f;
        this.c = 1.0f;
        l20 l20Var = l20.e;
        this.d = l20Var;
        this.e = l20Var;
        this.f = l20Var;
        this.g = l20Var;
        ByteBuffer byteBuffer = p20.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
