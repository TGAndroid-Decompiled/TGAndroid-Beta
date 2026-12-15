package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class txa implements w30 {
    public float b;
    public float c;
    public s30 d;
    public s30 e;
    public s30 f;
    public s30 g;
    public boolean h;
    public sxa i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override
    public final boolean a() {
        boolean z;
        if (this.n) {
            sxa sxaVar = this.i;
            if (sxaVar != null) {
                if (sxaVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                a7f.p(z);
                if (sxaVar.i.o() * sxaVar.k * sxaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer b() {
        boolean z;
        sxa sxaVar = this.i;
        if (sxaVar != null) {
            qxa qxaVar = sxaVar.i;
            int i = sxaVar.b;
            boolean z2 = true;
            if (sxaVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            a7f.p(z);
            int o = qxaVar.o() * sxaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                if (sxaVar.k < 0) {
                    z2 = false;
                }
                a7f.p(z2);
                int min = Math.min(byteBuffer.remaining() / (qxaVar.o() * i), sxaVar.k);
                qxaVar.b(min, byteBuffer);
                sxaVar.k -= min;
                System.arraycopy(qxaVar.h(), min * i, qxaVar.h(), 0, sxaVar.k * i);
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
                this.i = new sxa(i, i2, f, f2, i3, z);
            } else {
                sxa sxaVar = this.i;
                if (sxaVar != null) {
                    sxaVar.j = 0;
                    sxaVar.k = 0;
                    sxaVar.l = 0;
                    sxaVar.m = 0;
                    sxaVar.n = 0;
                    sxaVar.o = 0;
                    sxaVar.p = 0;
                    sxaVar.q = 0.0d;
                    sxaVar.i.flush();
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
        sxa sxaVar = this.i;
        sxaVar.getClass();
        this.l += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = sxaVar.b;
        qxa qxaVar = sxaVar.i;
        int o = remaining / (qxaVar.o() * i);
        qxaVar.p(o);
        qxaVar.a(remaining, byteBuffer);
        sxaVar.j += o;
        sxaVar.b();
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
        sxa sxaVar = this.i;
        if (sxaVar != null) {
            int i2 = sxaVar.j;
            float f = sxaVar.c;
            float f2 = sxaVar.d;
            int i3 = sxaVar.k + ((int) (((((((i2 - i) / (f / f2)) + sxaVar.o) + sxaVar.q) + sxaVar.l) / (sxaVar.e * f2)) + 0.5d));
            sxaVar.q = 0.0d;
            qxa qxaVar = sxaVar.i;
            int i4 = sxaVar.h << 1;
            qxaVar.p(i2 + i4);
            qxaVar.c(i2 * sxaVar.b, i4);
            sxaVar.j += i4;
            sxaVar.b();
            if (sxaVar.k > i3) {
                sxaVar.k = Math.max(i3, 0);
            }
            sxaVar.j = 0;
            sxaVar.o = 0;
            sxaVar.l = 0;
        }
        this.n = true;
    }

    @Override
    public final long g(long j) {
        if (this.m >= 1024) {
            long j2 = this.l;
            sxa sxaVar = this.i;
            sxaVar.getClass();
            long o = j2 - (sxaVar.i.o() * (sxaVar.j * sxaVar.b));
            int i = this.g.a;
            int i2 = this.f.a;
            long j3 = this.m;
            if (i == i2) {
                return gmc.b0(j, j3, o, RoundingMode.DOWN);
            }
            return gmc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
