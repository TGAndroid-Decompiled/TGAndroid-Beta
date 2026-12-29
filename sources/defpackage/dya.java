package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class dya implements q40 {
    public final boolean b;
    public int c;
    public float d = 1.0f;
    public float e = 1.0f;
    public m40 f;
    public m40 g;
    public m40 h;
    public m40 i;
    public boolean j;
    public cya k;
    public ByteBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    public dya(boolean z) {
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
            cya cyaVar = this.k;
            if (cyaVar != null) {
                if (cyaVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                wyh.q(z);
                if (cyaVar.i.o() * cyaVar.k * cyaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer d() {
        boolean z;
        cya cyaVar = this.k;
        if (cyaVar != null) {
            aya ayaVar = cyaVar.i;
            int i = cyaVar.b;
            boolean z2 = true;
            if (cyaVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            wyh.q(z);
            int o = ayaVar.o() * cyaVar.k * i;
            if (o > 0) {
                if (this.l.capacity() < o) {
                    this.l = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.l.clear();
                }
                ByteBuffer byteBuffer = this.l;
                if (cyaVar.k < 0) {
                    z2 = false;
                }
                wyh.q(z2);
                int min = Math.min(byteBuffer.remaining() / (ayaVar.o() * i), cyaVar.k);
                ayaVar.c(min, byteBuffer);
                cyaVar.k -= min;
                System.arraycopy(ayaVar.h(), min * i, ayaVar.h(), 0, cyaVar.k * i);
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
                this.k = new cya(i, i2, f, f2, i3, z);
            } else {
                cya cyaVar = this.k;
                if (cyaVar != null) {
                    cyaVar.j = 0;
                    cyaVar.k = 0;
                    cyaVar.l = 0;
                    cyaVar.m = 0;
                    cyaVar.n = 0;
                    cyaVar.o = 0;
                    cyaVar.p = 0;
                    cyaVar.q = 0.0d;
                    cyaVar.i.flush();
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
        cya cyaVar = this.k;
        cyaVar.getClass();
        this.n += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = cyaVar.b;
        aya ayaVar = cyaVar.i;
        int o = remaining / (ayaVar.o() * i);
        ayaVar.p(o);
        ayaVar.a(remaining, byteBuffer);
        cyaVar.j += o;
        cyaVar.b();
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
        cya cyaVar = this.k;
        if (cyaVar != null) {
            int i2 = cyaVar.j;
            float f = cyaVar.c;
            float f2 = cyaVar.d;
            int i3 = cyaVar.k + ((int) (((((((i2 - i) / (f / f2)) + cyaVar.o) + cyaVar.q) + cyaVar.l) / (cyaVar.e * f2)) + 0.5d));
            cyaVar.q = 0.0d;
            aya ayaVar = cyaVar.i;
            int i4 = cyaVar.h << 1;
            ayaVar.p(i2 + i4);
            ayaVar.d(i2 * cyaVar.b, i4);
            cyaVar.j += i4;
            cyaVar.b();
            if (cyaVar.k > i3) {
                cyaVar.k = Math.max(i3, 0);
            }
            cyaVar.j = 0;
            cyaVar.o = 0;
            cyaVar.l = 0;
        }
        this.p = true;
    }

    @Override
    public final long i(long j) {
        if (this.o >= 1024) {
            long j2 = this.n;
            cya cyaVar = this.k;
            cyaVar.getClass();
            long o = j2 - (cyaVar.i.o() * (cyaVar.j * cyaVar.b));
            int i = this.i.a;
            int i2 = this.h.a;
            long j3 = this.o;
            if (i == i2) {
                return lbf.g0(j, j3, o, RoundingMode.DOWN);
            }
            return lbf.g0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
