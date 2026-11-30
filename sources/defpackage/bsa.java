package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class bsa implements p20 {
    public float b;
    public float c;
    public l20 d;
    public l20 e;
    public l20 f;
    public l20 g;
    public boolean h;
    public asa i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override
    public final boolean a() {
        boolean z;
        if (this.n) {
            asa asaVar = this.i;
            if (asaVar != null) {
                if (asaVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                u0f.p(z);
                if (asaVar.i.o() * asaVar.k * asaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer b() {
        boolean z;
        asa asaVar = this.i;
        if (asaVar != null) {
            yra yraVar = asaVar.i;
            int i = asaVar.b;
            boolean z2 = true;
            if (asaVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            u0f.p(z);
            int o = yraVar.o() * asaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                if (asaVar.k < 0) {
                    z2 = false;
                }
                u0f.p(z2);
                int min = Math.min(byteBuffer.remaining() / (yraVar.o() * i), asaVar.k);
                yraVar.b(min, byteBuffer);
                asaVar.k -= min;
                System.arraycopy(yraVar.h(), min * i, yraVar.h(), 0, asaVar.k * i);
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
                this.i = new asa(i, i2, f, f2, i3, z);
            } else {
                asa asaVar = this.i;
                if (asaVar != null) {
                    asaVar.j = 0;
                    asaVar.k = 0;
                    asaVar.l = 0;
                    asaVar.m = 0;
                    asaVar.n = 0;
                    asaVar.o = 0;
                    asaVar.p = 0;
                    asaVar.q = 0.0d;
                    asaVar.i.flush();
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
        asa asaVar = this.i;
        asaVar.getClass();
        this.l += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = asaVar.b;
        yra yraVar = asaVar.i;
        int o = remaining / (yraVar.o() * i);
        yraVar.p(o);
        yraVar.a(remaining, byteBuffer);
        asaVar.j += o;
        asaVar.b();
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
        asa asaVar = this.i;
        if (asaVar != null) {
            int i2 = asaVar.j;
            float f = asaVar.c;
            float f2 = asaVar.d;
            int i3 = asaVar.k + ((int) (((((((i2 - i) / (f / f2)) + asaVar.o) + asaVar.q) + asaVar.l) / (asaVar.e * f2)) + 0.5d));
            asaVar.q = 0.0d;
            yra yraVar = asaVar.i;
            int i4 = asaVar.h << 1;
            yraVar.p(i2 + i4);
            yraVar.c(i2 * asaVar.b, i4);
            asaVar.j += i4;
            asaVar.b();
            if (asaVar.k > i3) {
                asaVar.k = Math.max(i3, 0);
            }
            asaVar.j = 0;
            asaVar.o = 0;
            asaVar.l = 0;
        }
        this.n = true;
    }

    @Override
    public final long g(long j) {
        if (this.m >= 1024) {
            long j2 = this.l;
            asa asaVar = this.i;
            asaVar.getClass();
            long o = j2 - (asaVar.i.o() * (asaVar.j * asaVar.b));
            int i = this.g.a;
            int i2 = this.f.a;
            long j3 = this.m;
            if (i == i2) {
                return egc.b0(j, j3, o, RoundingMode.DOWN);
            }
            return egc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
