package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class v5b implements g40 {
    public final boolean b;
    public int c;
    public float d = 1.0f;
    public float e = 1.0f;
    public c40 f;
    public c40 g;
    public c40 h;
    public c40 i;
    public boolean j;
    public u5b k;
    public ByteBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    public v5b(boolean z) {
        c40 c40Var = c40.e;
        this.f = c40Var;
        this.g = c40Var;
        this.h = c40Var;
        this.i = c40Var;
        ByteBuffer byteBuffer = g40.a;
        this.l = byteBuffer;
        this.m = byteBuffer;
        this.c = -1;
        this.b = z;
    }

    @Override
    public final boolean c() {
        boolean z;
        if (this.p) {
            u5b u5bVar = this.k;
            if (u5bVar != null) {
                if (u5bVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                nif.q(z);
                if (u5bVar.i.o() * u5bVar.k * u5bVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer d() {
        boolean z;
        u5b u5bVar = this.k;
        if (u5bVar != null) {
            s5b s5bVar = u5bVar.i;
            int i = u5bVar.b;
            boolean z2 = true;
            if (u5bVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            nif.q(z);
            int o = s5bVar.o() * u5bVar.k * i;
            if (o > 0) {
                if (this.l.capacity() < o) {
                    this.l = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.l.clear();
                }
                ByteBuffer byteBuffer = this.l;
                if (u5bVar.k < 0) {
                    z2 = false;
                }
                nif.q(z2);
                int min = Math.min(byteBuffer.remaining() / (s5bVar.o() * i), u5bVar.k);
                s5bVar.c(min, byteBuffer);
                u5bVar.k -= min;
                System.arraycopy(s5bVar.h(), min * i, s5bVar.h(), 0, u5bVar.k * i);
                this.l.flip();
                this.o += o;
                this.m = this.l;
            }
        }
        ByteBuffer byteBuffer2 = this.m;
        this.m = g40.a;
        return byteBuffer2;
    }

    @Override
    public final void e(e40 e40Var) {
        boolean z;
        if (isActive()) {
            c40 c40Var = this.f;
            this.h = c40Var;
            c40 c40Var2 = this.g;
            this.i = c40Var2;
            if (this.j) {
                int i = c40Var.a;
                int i2 = c40Var.b;
                float f = this.d;
                float f2 = this.e;
                int i3 = c40Var2.a;
                if (c40Var.c == 4) {
                    z = true;
                } else {
                    z = false;
                }
                this.k = new u5b(i, i2, f, f2, i3, z);
            } else {
                u5b u5bVar = this.k;
                if (u5bVar != null) {
                    u5bVar.j = 0;
                    u5bVar.k = 0;
                    u5bVar.l = 0;
                    u5bVar.m = 0;
                    u5bVar.n = 0;
                    u5bVar.o = 0;
                    u5bVar.p = 0;
                    u5bVar.q = 0.0d;
                    u5bVar.i.flush();
                }
            }
        }
        this.m = g40.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override
    public final void f(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        u5b u5bVar = this.k;
        u5bVar.getClass();
        this.n += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = u5bVar.b;
        s5b s5bVar = u5bVar.i;
        int o = remaining / (s5bVar.o() * i);
        s5bVar.p(o);
        s5bVar.a(remaining, byteBuffer);
        u5bVar.j += o;
        u5bVar.b();
    }

    @Override
    public final c40 g(c40 c40Var) {
        int i = c40Var.c;
        if (i != 2 && i != 4) {
            throw new f40(c40Var);
        }
        int i2 = this.c;
        if (i2 == -1) {
            i2 = c40Var.a;
        }
        this.f = c40Var;
        c40 c40Var2 = new c40(i2, c40Var.b, c40Var.c);
        this.g = c40Var2;
        this.j = true;
        return c40Var2;
    }

    @Override
    public final void h() {
        int i;
        u5b u5bVar = this.k;
        if (u5bVar != null) {
            int i2 = u5bVar.j;
            float f = u5bVar.c;
            float f2 = u5bVar.d;
            int i3 = u5bVar.k + ((int) (((((((i2 - i) / (f / f2)) + u5bVar.o) + u5bVar.q) + u5bVar.l) / (u5bVar.e * f2)) + 0.5d));
            u5bVar.q = 0.0d;
            s5b s5bVar = u5bVar.i;
            int i4 = u5bVar.h << 1;
            s5bVar.p(i2 + i4);
            s5bVar.d(i2 * u5bVar.b, i4);
            u5bVar.j += i4;
            u5bVar.b();
            if (u5bVar.k > i3) {
                u5bVar.k = Math.max(i3, 0);
            }
            u5bVar.j = 0;
            u5bVar.o = 0;
            u5bVar.l = 0;
        }
        this.p = true;
    }

    @Override
    public final long i(long j) {
        if (this.o >= 1024) {
            long j2 = this.n;
            u5b u5bVar = this.k;
            u5bVar.getClass();
            long o = j2 - (u5bVar.i.o() * (u5bVar.j * u5bVar.b));
            int i = this.i.a;
            int i2 = this.h.a;
            long j3 = this.o;
            if (i == i2) {
                return ovc.g0(j, j3, o, RoundingMode.DOWN);
            }
            return ovc.g0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
        c40 c40Var = c40.e;
        this.f = c40Var;
        this.g = c40Var;
        this.h = c40Var;
        this.i = c40Var;
        ByteBuffer byteBuffer = g40.a;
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
