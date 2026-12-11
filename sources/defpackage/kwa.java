package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class kwa implements w30 {
    public float b;
    public float c;
    public s30 d;
    public s30 e;
    public s30 f;
    public s30 g;
    public boolean h;
    public jwa i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override
    public final boolean a() {
        boolean z;
        if (this.n) {
            jwa jwaVar = this.i;
            if (jwaVar != null) {
                if (jwaVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                g5f.p(z);
                if (jwaVar.i.o() * jwaVar.k * jwaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer b() {
        boolean z;
        jwa jwaVar = this.i;
        if (jwaVar != null) {
            hwa hwaVar = jwaVar.i;
            int i = jwaVar.b;
            boolean z2 = true;
            if (jwaVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            g5f.p(z);
            int o = hwaVar.o() * jwaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                if (jwaVar.k < 0) {
                    z2 = false;
                }
                g5f.p(z2);
                int min = Math.min(byteBuffer.remaining() / (hwaVar.o() * i), jwaVar.k);
                hwaVar.b(min, byteBuffer);
                jwaVar.k -= min;
                System.arraycopy(hwaVar.h(), min * i, hwaVar.h(), 0, jwaVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = w30.a;
        return byteBuffer2;
    }

    @Override
    public final void c(u30 u30Var) {
        boolean z;
        if (isActive()) {
            s30 s30Var = this.d;
            this.f = s30Var;
            s30 s30Var2 = this.e;
            this.g = s30Var2;
            if (this.h) {
                int i = s30Var.a;
                int i2 = s30Var.b;
                float f = this.b;
                float f2 = this.c;
                int i3 = s30Var2.a;
                if (s30Var.c == 4) {
                    z = true;
                } else {
                    z = false;
                }
                this.i = new jwa(i, i2, f, f2, i3, z);
            } else {
                jwa jwaVar = this.i;
                if (jwaVar != null) {
                    jwaVar.j = 0;
                    jwaVar.k = 0;
                    jwaVar.l = 0;
                    jwaVar.m = 0;
                    jwaVar.n = 0;
                    jwaVar.o = 0;
                    jwaVar.p = 0;
                    jwaVar.q = 0.0d;
                    jwaVar.i.flush();
                }
            }
        }
        this.k = w30.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override
    public final void d(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        jwa jwaVar = this.i;
        jwaVar.getClass();
        this.l += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = jwaVar.b;
        hwa hwaVar = jwaVar.i;
        int o = remaining / (hwaVar.o() * i);
        hwaVar.p(o);
        hwaVar.a(remaining, byteBuffer);
        jwaVar.j += o;
        jwaVar.b();
    }

    @Override
    public final s30 e(s30 s30Var) {
        int i = s30Var.c;
        if (i != 2 && i != 4) {
            throw new v30(s30Var);
        }
        int i2 = s30Var.a;
        this.d = s30Var;
        s30 s30Var2 = new s30(i2, s30Var.b, i);
        this.e = s30Var2;
        this.h = true;
        return s30Var2;
    }

    @Override
    public final void f() {
        int i;
        jwa jwaVar = this.i;
        if (jwaVar != null) {
            int i2 = jwaVar.j;
            float f = jwaVar.c;
            float f2 = jwaVar.d;
            int i3 = jwaVar.k + ((int) (((((((i2 - i) / (f / f2)) + jwaVar.o) + jwaVar.q) + jwaVar.l) / (jwaVar.e * f2)) + 0.5d));
            jwaVar.q = 0.0d;
            hwa hwaVar = jwaVar.i;
            int i4 = jwaVar.h << 1;
            hwaVar.p(i2 + i4);
            hwaVar.c(i2 * jwaVar.b, i4);
            jwaVar.j += i4;
            jwaVar.b();
            if (jwaVar.k > i3) {
                jwaVar.k = Math.max(i3, 0);
            }
            jwaVar.j = 0;
            jwaVar.o = 0;
            jwaVar.l = 0;
        }
        this.n = true;
    }

    @Override
    public final long g(long j) {
        if (this.m >= 1024) {
            long j2 = this.l;
            jwa jwaVar = this.i;
            jwaVar.getClass();
            long o = j2 - (jwaVar.i.o() * (jwaVar.j * jwaVar.b));
            int i = this.g.a;
            int i2 = this.f.a;
            long j3 = this.m;
            if (i == i2) {
                return nkc.b0(j, j3, o, RoundingMode.DOWN);
            }
            return nkc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
        s30 s30Var = s30.e;
        this.d = s30Var;
        this.e = s30Var;
        this.f = s30Var;
        this.g = s30Var;
        ByteBuffer byteBuffer = w30.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
