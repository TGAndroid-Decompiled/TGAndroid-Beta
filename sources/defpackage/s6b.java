package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class s6b implements h50 {
    public final boolean b;
    public int c;
    public float d = 1.0f;
    public float e = 1.0f;
    public d50 f;
    public d50 g;
    public d50 h;
    public d50 i;
    public boolean j;
    public r6b k;
    public ByteBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    public s6b(boolean z) {
        d50 d50Var = d50.e;
        this.f = d50Var;
        this.g = d50Var;
        this.h = d50Var;
        this.i = d50Var;
        ByteBuffer byteBuffer = h50.a;
        this.l = byteBuffer;
        this.m = byteBuffer;
        this.c = -1;
        this.b = z;
    }

    @Override
    public final boolean c() {
        boolean z;
        if (this.p) {
            r6b r6bVar = this.k;
            if (r6bVar != null) {
                if (r6bVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                tjf.q(z);
                if (r6bVar.i.o() * r6bVar.k * r6bVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer d() {
        boolean z;
        r6b r6bVar = this.k;
        if (r6bVar != null) {
            p6b p6bVar = r6bVar.i;
            int i = r6bVar.b;
            boolean z2 = true;
            if (r6bVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            tjf.q(z);
            int o = p6bVar.o() * r6bVar.k * i;
            if (o > 0) {
                if (this.l.capacity() < o) {
                    this.l = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.l.clear();
                }
                ByteBuffer byteBuffer = this.l;
                if (r6bVar.k < 0) {
                    z2 = false;
                }
                tjf.q(z2);
                int min = Math.min(byteBuffer.remaining() / (p6bVar.o() * i), r6bVar.k);
                p6bVar.c(min, byteBuffer);
                r6bVar.k -= min;
                System.arraycopy(p6bVar.h(), min * i, p6bVar.h(), 0, r6bVar.k * i);
                this.l.flip();
                this.o += o;
                this.m = this.l;
            }
        }
        ByteBuffer byteBuffer2 = this.m;
        this.m = h50.a;
        return byteBuffer2;
    }

    @Override
    public final void e(f50 f50Var) {
        boolean z;
        if (isActive()) {
            d50 d50Var = this.f;
            this.h = d50Var;
            d50 d50Var2 = this.g;
            this.i = d50Var2;
            if (this.j) {
                int i = d50Var.a;
                int i2 = d50Var.b;
                float f = this.d;
                float f2 = this.e;
                int i3 = d50Var2.a;
                if (d50Var.c == 4) {
                    z = true;
                } else {
                    z = false;
                }
                this.k = new r6b(i, i2, f, f2, i3, z);
            } else {
                r6b r6bVar = this.k;
                if (r6bVar != null) {
                    r6bVar.j = 0;
                    r6bVar.k = 0;
                    r6bVar.l = 0;
                    r6bVar.m = 0;
                    r6bVar.n = 0;
                    r6bVar.o = 0;
                    r6bVar.p = 0;
                    r6bVar.q = 0.0d;
                    r6bVar.i.flush();
                }
            }
        }
        this.m = h50.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override
    public final void f(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        r6b r6bVar = this.k;
        r6bVar.getClass();
        this.n += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = r6bVar.b;
        p6b p6bVar = r6bVar.i;
        int o = remaining / (p6bVar.o() * i);
        p6bVar.p(o);
        p6bVar.a(remaining, byteBuffer);
        r6bVar.j += o;
        r6bVar.b();
    }

    @Override
    public final d50 g(d50 d50Var) {
        int i = d50Var.c;
        if (i != 2 && i != 4) {
            throw new g50(d50Var);
        }
        int i2 = this.c;
        if (i2 == -1) {
            i2 = d50Var.a;
        }
        this.f = d50Var;
        d50 d50Var2 = new d50(i2, d50Var.b, d50Var.c);
        this.g = d50Var2;
        this.j = true;
        return d50Var2;
    }

    @Override
    public final void h() {
        int i;
        r6b r6bVar = this.k;
        if (r6bVar != null) {
            int i2 = r6bVar.j;
            float f = r6bVar.c;
            float f2 = r6bVar.d;
            int i3 = r6bVar.k + ((int) (((((((i2 - i) / (f / f2)) + r6bVar.o) + r6bVar.q) + r6bVar.l) / (r6bVar.e * f2)) + 0.5d));
            r6bVar.q = 0.0d;
            p6b p6bVar = r6bVar.i;
            int i4 = r6bVar.h << 1;
            p6bVar.p(i2 + i4);
            p6bVar.d(i2 * r6bVar.b, i4);
            r6bVar.j += i4;
            r6bVar.b();
            if (r6bVar.k > i3) {
                r6bVar.k = Math.max(i3, 0);
            }
            r6bVar.j = 0;
            r6bVar.o = 0;
            r6bVar.l = 0;
        }
        this.p = true;
    }

    @Override
    public final long i(long j) {
        if (this.o >= 1024) {
            long j2 = this.n;
            r6b r6bVar = this.k;
            r6bVar.getClass();
            long o = j2 - (r6bVar.i.o() * (r6bVar.j * r6bVar.b));
            int i = this.i.a;
            int i2 = this.h.a;
            long j3 = this.o;
            if (i == i2) {
                return swc.g0(j, j3, o, RoundingMode.DOWN);
            }
            return swc.g0(j, j3 * i2, o * i, RoundingMode.DOWN);
        }
        return (long) (j / this.d);
    }

    @Override
    public final boolean isActive() {
        if (this.g.a != -1) {
            if (this.b || Math.abs(this.d - 1.0f) >= 1.0E-4f || Math.abs(this.e - 1.0f) >= 1.0E-4f || this.g.a != this.f.a) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void reset() {
        this.d = 1.0f;
        this.e = 1.0f;
        d50 d50Var = d50.e;
        this.f = d50Var;
        this.g = d50Var;
        this.h = d50Var;
        this.i = d50Var;
        ByteBuffer byteBuffer = h50.a;
        this.l = byteBuffer;
        this.m = byteBuffer;
        this.c = -1;
        this.j = false;
        this.k = null;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }
}
