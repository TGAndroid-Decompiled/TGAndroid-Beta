package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class iwa implements q40 {
    public final boolean b;
    public int c;
    public float d = 1.0f;
    public float e = 1.0f;
    public m40 f;
    public m40 g;
    public m40 h;
    public m40 i;
    public boolean j;
    public hwa k;
    public ByteBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    public iwa(boolean z) {
        m40 m40Var = m40.e;
        this.f = m40Var;
        this.g = m40Var;
        this.h = m40Var;
        this.i = m40Var;
        ByteBuffer byteBuffer = q40.a;
        this.l = byteBuffer;
        this.m = byteBuffer;
        this.c = -1;
        this.b = z;
    }

    @Override
    public final boolean c() {
        boolean z;
        if (this.p) {
            hwa hwaVar = this.k;
            if (hwaVar != null) {
                if (hwaVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                evh.q(z);
                if (hwaVar.i.o() * hwaVar.k * hwaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer d() {
        boolean z;
        hwa hwaVar = this.k;
        if (hwaVar != null) {
            fwa fwaVar = hwaVar.i;
            int i = hwaVar.b;
            boolean z2 = true;
            if (hwaVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            evh.q(z);
            int o = fwaVar.o() * hwaVar.k * i;
            if (o > 0) {
                if (this.l.capacity() < o) {
                    this.l = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.l.clear();
                }
                ByteBuffer byteBuffer = this.l;
                if (hwaVar.k < 0) {
                    z2 = false;
                }
                evh.q(z2);
                int min = Math.min(byteBuffer.remaining() / (fwaVar.o() * i), hwaVar.k);
                fwaVar.c(min, byteBuffer);
                hwaVar.k -= min;
                System.arraycopy(fwaVar.h(), min * i, fwaVar.h(), 0, hwaVar.k * i);
                this.l.flip();
                this.o += o;
                this.m = this.l;
            }
        }
        ByteBuffer byteBuffer2 = this.m;
        this.m = q40.a;
        return byteBuffer2;
    }

    @Override
    public final void e(o40 o40Var) {
        boolean z;
        if (isActive()) {
            m40 m40Var = this.f;
            this.h = m40Var;
            m40 m40Var2 = this.g;
            this.i = m40Var2;
            if (this.j) {
                int i = m40Var.a;
                int i2 = m40Var.b;
                float f = this.d;
                float f2 = this.e;
                int i3 = m40Var2.a;
                if (m40Var.c == 4) {
                    z = true;
                } else {
                    z = false;
                }
                this.k = new hwa(i, i2, f, f2, i3, z);
            } else {
                hwa hwaVar = this.k;
                if (hwaVar != null) {
                    hwaVar.j = 0;
                    hwaVar.k = 0;
                    hwaVar.l = 0;
                    hwaVar.m = 0;
                    hwaVar.n = 0;
                    hwaVar.o = 0;
                    hwaVar.p = 0;
                    hwaVar.q = 0.0d;
                    hwaVar.i.flush();
                }
            }
        }
        this.m = q40.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override
    public final void f(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        hwa hwaVar = this.k;
        hwaVar.getClass();
        this.n += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = hwaVar.b;
        fwa fwaVar = hwaVar.i;
        int o = remaining / (fwaVar.o() * i);
        fwaVar.p(o);
        fwaVar.a(remaining, byteBuffer);
        hwaVar.j += o;
        hwaVar.b();
    }

    @Override
    public final m40 g(m40 m40Var) {
        int i = m40Var.c;
        if (i != 2 && i != 4) {
            throw new p40(m40Var);
        }
        int i2 = this.c;
        if (i2 == -1) {
            i2 = m40Var.a;
        }
        this.f = m40Var;
        m40 m40Var2 = new m40(i2, m40Var.b, m40Var.c);
        this.g = m40Var2;
        this.j = true;
        return m40Var2;
    }

    @Override
    public final void h() {
        int i;
        hwa hwaVar = this.k;
        if (hwaVar != null) {
            int i2 = hwaVar.j;
            float f = hwaVar.c;
            float f2 = hwaVar.d;
            int i3 = hwaVar.k + ((int) (((((((i2 - i) / (f / f2)) + hwaVar.o) + hwaVar.q) + hwaVar.l) / (hwaVar.e * f2)) + 0.5d));
            hwaVar.q = 0.0d;
            fwa fwaVar = hwaVar.i;
            int i4 = hwaVar.h << 1;
            fwaVar.p(i2 + i4);
            fwaVar.d(i2 * hwaVar.b, i4);
            hwaVar.j += i4;
            hwaVar.b();
            if (hwaVar.k > i3) {
                hwaVar.k = Math.max(i3, 0);
            }
            hwaVar.j = 0;
            hwaVar.o = 0;
            hwaVar.l = 0;
        }
        this.p = true;
    }

    @Override
    public final long i(long j) {
        if (this.o >= 1024) {
            long j2 = this.n;
            hwa hwaVar = this.k;
            hwaVar.getClass();
            long o = j2 - (hwaVar.i.o() * (hwaVar.j * hwaVar.b));
            int i = this.i.a;
            int i2 = this.h.a;
            long j3 = this.o;
            if (i == i2) {
                return t7f.g0(j, j3, o, RoundingMode.DOWN);
            }
            return t7f.g0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
        m40 m40Var = m40.e;
        this.f = m40Var;
        this.g = m40Var;
        this.h = m40Var;
        this.i = m40Var;
        ByteBuffer byteBuffer = q40.a;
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
