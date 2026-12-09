package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class qwa implements x30 {
    public float b;
    public float c;
    public t30 d;
    public t30 e;
    public t30 f;
    public t30 g;
    public boolean h;
    public pwa i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override
    public final boolean a() {
        boolean z;
        if (this.n) {
            pwa pwaVar = this.i;
            if (pwaVar != null) {
                if (pwaVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                p5f.p(z);
                if (pwaVar.i.o() * pwaVar.k * pwaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer b() {
        boolean z;
        pwa pwaVar = this.i;
        if (pwaVar != null) {
            nwa nwaVar = pwaVar.i;
            int i = pwaVar.b;
            boolean z2 = true;
            if (pwaVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            p5f.p(z);
            int o = nwaVar.o() * pwaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                if (pwaVar.k < 0) {
                    z2 = false;
                }
                p5f.p(z2);
                int min = Math.min(byteBuffer.remaining() / (nwaVar.o() * i), pwaVar.k);
                nwaVar.b(min, byteBuffer);
                pwaVar.k -= min;
                System.arraycopy(nwaVar.h(), min * i, nwaVar.h(), 0, pwaVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = x30.a;
        return byteBuffer2;
    }

    @Override
    public final void c(v30 v30Var) {
        boolean z;
        if (isActive()) {
            t30 t30Var = this.d;
            this.f = t30Var;
            t30 t30Var2 = this.e;
            this.g = t30Var2;
            if (this.h) {
                int i = t30Var.a;
                int i2 = t30Var.b;
                float f = this.b;
                float f2 = this.c;
                int i3 = t30Var2.a;
                if (t30Var.c == 4) {
                    z = true;
                } else {
                    z = false;
                }
                this.i = new pwa(i, i2, f, f2, i3, z);
            } else {
                pwa pwaVar = this.i;
                if (pwaVar != null) {
                    pwaVar.j = 0;
                    pwaVar.k = 0;
                    pwaVar.l = 0;
                    pwaVar.m = 0;
                    pwaVar.n = 0;
                    pwaVar.o = 0;
                    pwaVar.p = 0;
                    pwaVar.q = 0.0d;
                    pwaVar.i.flush();
                }
            }
        }
        this.k = x30.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override
    public final void d(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        pwa pwaVar = this.i;
        pwaVar.getClass();
        this.l += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = pwaVar.b;
        nwa nwaVar = pwaVar.i;
        int o = remaining / (nwaVar.o() * i);
        nwaVar.p(o);
        nwaVar.a(remaining, byteBuffer);
        pwaVar.j += o;
        pwaVar.b();
    }

    @Override
    public final t30 e(t30 t30Var) {
        int i = t30Var.c;
        if (i != 2 && i != 4) {
            throw new w30(t30Var);
        }
        int i2 = t30Var.a;
        this.d = t30Var;
        t30 t30Var2 = new t30(i2, t30Var.b, i);
        this.e = t30Var2;
        this.h = true;
        return t30Var2;
    }

    @Override
    public final void f() {
        int i;
        pwa pwaVar = this.i;
        if (pwaVar != null) {
            int i2 = pwaVar.j;
            float f = pwaVar.c;
            float f2 = pwaVar.d;
            int i3 = pwaVar.k + ((int) (((((((i2 - i) / (f / f2)) + pwaVar.o) + pwaVar.q) + pwaVar.l) / (pwaVar.e * f2)) + 0.5d));
            pwaVar.q = 0.0d;
            nwa nwaVar = pwaVar.i;
            int i4 = pwaVar.h << 1;
            nwaVar.p(i2 + i4);
            nwaVar.c(i2 * pwaVar.b, i4);
            pwaVar.j += i4;
            pwaVar.b();
            if (pwaVar.k > i3) {
                pwaVar.k = Math.max(i3, 0);
            }
            pwaVar.j = 0;
            pwaVar.o = 0;
            pwaVar.l = 0;
        }
        this.n = true;
    }

    @Override
    public final long g(long j) {
        if (this.m >= 1024) {
            long j2 = this.l;
            pwa pwaVar = this.i;
            pwaVar.getClass();
            long o = j2 - (pwaVar.i.o() * (pwaVar.j * pwaVar.b));
            int i = this.g.a;
            int i2 = this.f.a;
            long j3 = this.m;
            if (i == i2) {
                return wkc.b0(j, j3, o, RoundingMode.DOWN);
            }
            return wkc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
        t30 t30Var = t30.e;
        this.d = t30Var;
        this.e = t30Var;
        this.f = t30Var;
        this.g = t30Var;
        ByteBuffer byteBuffer = x30.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
