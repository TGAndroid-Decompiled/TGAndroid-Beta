package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class fta implements z20 {
    public float b;
    public float c;
    public v20 d;
    public v20 e;
    public v20 f;
    public v20 g;
    public boolean h;
    public eta i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override
    public final boolean a() {
        boolean z;
        if (this.n) {
            eta etaVar = this.i;
            if (etaVar != null) {
                if (etaVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                x1f.p(z);
                if (etaVar.i.o() * etaVar.k * etaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer b() {
        boolean z;
        eta etaVar = this.i;
        if (etaVar != null) {
            cta ctaVar = etaVar.i;
            int i = etaVar.b;
            boolean z2 = true;
            if (etaVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            x1f.p(z);
            int o = ctaVar.o() * etaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                if (etaVar.k < 0) {
                    z2 = false;
                }
                x1f.p(z2);
                int min = Math.min(byteBuffer.remaining() / (ctaVar.o() * i), etaVar.k);
                ctaVar.b(min, byteBuffer);
                etaVar.k -= min;
                System.arraycopy(ctaVar.h(), min * i, ctaVar.h(), 0, etaVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = z20.a;
        return byteBuffer2;
    }

    @Override
    public final void c(x20 x20Var) {
        boolean z;
        if (isActive()) {
            v20 v20Var = this.d;
            this.f = v20Var;
            v20 v20Var2 = this.e;
            this.g = v20Var2;
            if (this.h) {
                int i = v20Var.a;
                int i2 = v20Var.b;
                float f = this.b;
                float f2 = this.c;
                int i3 = v20Var2.a;
                if (v20Var.c == 4) {
                    z = true;
                } else {
                    z = false;
                }
                this.i = new eta(i, i2, f, f2, i3, z);
            } else {
                eta etaVar = this.i;
                if (etaVar != null) {
                    etaVar.j = 0;
                    etaVar.k = 0;
                    etaVar.l = 0;
                    etaVar.m = 0;
                    etaVar.n = 0;
                    etaVar.o = 0;
                    etaVar.p = 0;
                    etaVar.q = 0.0d;
                    etaVar.i.flush();
                }
            }
        }
        this.k = z20.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override
    public final void d(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        eta etaVar = this.i;
        etaVar.getClass();
        this.l += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = etaVar.b;
        cta ctaVar = etaVar.i;
        int o = remaining / (ctaVar.o() * i);
        ctaVar.p(o);
        ctaVar.a(remaining, byteBuffer);
        etaVar.j += o;
        etaVar.b();
    }

    @Override
    public final v20 e(v20 v20Var) {
        int i = v20Var.c;
        if (i != 2 && i != 4) {
            throw new y20(v20Var);
        }
        int i2 = v20Var.a;
        this.d = v20Var;
        v20 v20Var2 = new v20(i2, v20Var.b, i);
        this.e = v20Var2;
        this.h = true;
        return v20Var2;
    }

    @Override
    public final void f() {
        int i;
        eta etaVar = this.i;
        if (etaVar != null) {
            int i2 = etaVar.j;
            float f = etaVar.c;
            float f2 = etaVar.d;
            int i3 = etaVar.k + ((int) (((((((i2 - i) / (f / f2)) + etaVar.o) + etaVar.q) + etaVar.l) / (etaVar.e * f2)) + 0.5d));
            etaVar.q = 0.0d;
            cta ctaVar = etaVar.i;
            int i4 = etaVar.h << 1;
            ctaVar.p(i2 + i4);
            ctaVar.c(i2 * etaVar.b, i4);
            etaVar.j += i4;
            etaVar.b();
            if (etaVar.k > i3) {
                etaVar.k = Math.max(i3, 0);
            }
            etaVar.j = 0;
            etaVar.o = 0;
            etaVar.l = 0;
        }
        this.n = true;
    }

    @Override
    public final long g(long j) {
        if (this.m >= 1024) {
            long j2 = this.l;
            eta etaVar = this.i;
            etaVar.getClass();
            long o = j2 - (etaVar.i.o() * (etaVar.j * etaVar.b));
            int i = this.g.a;
            int i2 = this.f.a;
            long j3 = this.m;
            if (i == i2) {
                return jhc.b0(j, j3, o, RoundingMode.DOWN);
            }
            return jhc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
        v20 v20Var = v20.e;
        this.d = v20Var;
        this.e = v20Var;
        this.f = v20Var;
        this.g = v20Var;
        ByteBuffer byteBuffer = z20.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
