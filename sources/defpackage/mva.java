package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class mva implements n30 {
    public float b;
    public float c;
    public j30 d;
    public j30 e;
    public j30 f;
    public j30 g;
    public boolean h;
    public lva i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override
    public final boolean a() {
        boolean z;
        if (this.n) {
            lva lvaVar = this.i;
            if (lvaVar != null) {
                if (lvaVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                q4f.p(z);
                if (lvaVar.i.o() * lvaVar.k * lvaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer b() {
        boolean z;
        lva lvaVar = this.i;
        if (lvaVar != null) {
            jva jvaVar = lvaVar.i;
            int i = lvaVar.b;
            boolean z2 = true;
            if (lvaVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            q4f.p(z);
            int o = jvaVar.o() * lvaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                if (lvaVar.k < 0) {
                    z2 = false;
                }
                q4f.p(z2);
                int min = Math.min(byteBuffer.remaining() / (jvaVar.o() * i), lvaVar.k);
                jvaVar.b(min, byteBuffer);
                lvaVar.k -= min;
                System.arraycopy(jvaVar.h(), min * i, jvaVar.h(), 0, lvaVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = n30.a;
        return byteBuffer2;
    }

    @Override
    public final void c(l30 l30Var) {
        boolean z;
        if (isActive()) {
            j30 j30Var = this.d;
            this.f = j30Var;
            j30 j30Var2 = this.e;
            this.g = j30Var2;
            if (this.h) {
                int i = j30Var.a;
                int i2 = j30Var.b;
                float f = this.b;
                float f2 = this.c;
                int i3 = j30Var2.a;
                if (j30Var.c == 4) {
                    z = true;
                } else {
                    z = false;
                }
                this.i = new lva(i, i2, f, f2, i3, z);
            } else {
                lva lvaVar = this.i;
                if (lvaVar != null) {
                    lvaVar.j = 0;
                    lvaVar.k = 0;
                    lvaVar.l = 0;
                    lvaVar.m = 0;
                    lvaVar.n = 0;
                    lvaVar.o = 0;
                    lvaVar.p = 0;
                    lvaVar.q = 0.0d;
                    lvaVar.i.flush();
                }
            }
        }
        this.k = n30.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override
    public final void d(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        lva lvaVar = this.i;
        lvaVar.getClass();
        this.l += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = lvaVar.b;
        jva jvaVar = lvaVar.i;
        int o = remaining / (jvaVar.o() * i);
        jvaVar.p(o);
        jvaVar.a(remaining, byteBuffer);
        lvaVar.j += o;
        lvaVar.b();
    }

    @Override
    public final j30 e(j30 j30Var) {
        int i = j30Var.c;
        if (i != 2 && i != 4) {
            throw new m30(j30Var);
        }
        int i2 = j30Var.a;
        this.d = j30Var;
        j30 j30Var2 = new j30(i2, j30Var.b, i);
        this.e = j30Var2;
        this.h = true;
        return j30Var2;
    }

    @Override
    public final void f() {
        int i;
        lva lvaVar = this.i;
        if (lvaVar != null) {
            int i2 = lvaVar.j;
            float f = lvaVar.c;
            float f2 = lvaVar.d;
            int i3 = lvaVar.k + ((int) (((((((i2 - i) / (f / f2)) + lvaVar.o) + lvaVar.q) + lvaVar.l) / (lvaVar.e * f2)) + 0.5d));
            lvaVar.q = 0.0d;
            jva jvaVar = lvaVar.i;
            int i4 = lvaVar.h << 1;
            jvaVar.p(i2 + i4);
            jvaVar.c(i2 * lvaVar.b, i4);
            lvaVar.j += i4;
            lvaVar.b();
            if (lvaVar.k > i3) {
                lvaVar.k = Math.max(i3, 0);
            }
            lvaVar.j = 0;
            lvaVar.o = 0;
            lvaVar.l = 0;
        }
        this.n = true;
    }

    @Override
    public final long g(long j) {
        if (this.m >= 1024) {
            long j2 = this.l;
            lva lvaVar = this.i;
            lvaVar.getClass();
            long o = j2 - (lvaVar.i.o() * (lvaVar.j * lvaVar.b));
            int i = this.g.a;
            int i2 = this.f.a;
            long j3 = this.m;
            if (i == i2) {
                return wjc.b0(j, j3, o, RoundingMode.DOWN);
            }
            return wjc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
        j30 j30Var = j30.e;
        this.d = j30Var;
        this.e = j30Var;
        this.f = j30Var;
        this.g = j30Var;
        ByteBuffer byteBuffer = n30.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
