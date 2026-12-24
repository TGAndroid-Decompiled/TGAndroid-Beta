package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class r7b implements h50 {
    public final boolean b;
    public int c;
    public float d = 1.0f;
    public float e = 1.0f;
    public d50 f;
    public d50 g;
    public d50 h;
    public d50 i;
    public boolean j;
    public q7b k;
    public ByteBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    public r7b(boolean z) {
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
            q7b q7bVar = this.k;
            if (q7bVar != null) {
                if (q7bVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                alf.q(z);
                if (q7bVar.i.o() * q7bVar.k * q7bVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer d() {
        boolean z;
        q7b q7bVar = this.k;
        if (q7bVar != null) {
            o7b o7bVar = q7bVar.i;
            int i = q7bVar.b;
            boolean z2 = true;
            if (q7bVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            alf.q(z);
            int o = o7bVar.o() * q7bVar.k * i;
            if (o > 0) {
                if (this.l.capacity() < o) {
                    this.l = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.l.clear();
                }
                ByteBuffer byteBuffer = this.l;
                if (q7bVar.k < 0) {
                    z2 = false;
                }
                alf.q(z2);
                int min = Math.min(byteBuffer.remaining() / (o7bVar.o() * i), q7bVar.k);
                o7bVar.c(min, byteBuffer);
                q7bVar.k -= min;
                System.arraycopy(o7bVar.h(), min * i, o7bVar.h(), 0, q7bVar.k * i);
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
                this.k = new q7b(i, i2, f, f2, i3, z);
            } else {
                q7b q7bVar = this.k;
                if (q7bVar != null) {
                    q7bVar.j = 0;
                    q7bVar.k = 0;
                    q7bVar.l = 0;
                    q7bVar.m = 0;
                    q7bVar.n = 0;
                    q7bVar.o = 0;
                    q7bVar.p = 0;
                    q7bVar.q = 0.0d;
                    q7bVar.i.flush();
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
        q7b q7bVar = this.k;
        q7bVar.getClass();
        this.n += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = q7bVar.b;
        o7b o7bVar = q7bVar.i;
        int o = remaining / (o7bVar.o() * i);
        o7bVar.p(o);
        o7bVar.a(remaining, byteBuffer);
        q7bVar.j += o;
        q7bVar.b();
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
        q7b q7bVar = this.k;
        if (q7bVar != null) {
            int i2 = q7bVar.j;
            float f = q7bVar.c;
            float f2 = q7bVar.d;
            int i3 = q7bVar.k + ((int) (((((((i2 - i) / (f / f2)) + q7bVar.o) + q7bVar.q) + q7bVar.l) / (q7bVar.e * f2)) + 0.5d));
            q7bVar.q = 0.0d;
            o7b o7bVar = q7bVar.i;
            int i4 = q7bVar.h << 1;
            o7bVar.p(i2 + i4);
            o7bVar.d(i2 * q7bVar.b, i4);
            q7bVar.j += i4;
            q7bVar.b();
            if (q7bVar.k > i3) {
                q7bVar.k = Math.max(i3, 0);
            }
            q7bVar.j = 0;
            q7bVar.o = 0;
            q7bVar.l = 0;
        }
        this.p = true;
    }

    @Override
    public final long i(long j) {
        if (this.o >= 1024) {
            long j2 = this.n;
            q7b q7bVar = this.k;
            q7bVar.getClass();
            long o = j2 - (q7bVar.i.o() * (q7bVar.j * q7bVar.b));
            int i = this.i.a;
            int i2 = this.h.a;
            long j3 = this.o;
            if (i == i2) {
                return ayc.g0(j, j3, o, RoundingMode.DOWN);
            }
            return ayc.g0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
