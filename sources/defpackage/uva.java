package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class uva implements s30 {
    public float b;
    public float c;
    public o30 d;
    public o30 e;
    public o30 f;
    public o30 g;
    public boolean h;
    public tva i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override
    public final boolean a() {
        boolean z;
        if (this.n) {
            tva tvaVar = this.i;
            if (tvaVar != null) {
                if (tvaVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                u4f.p(z);
                if (tvaVar.i.o() * tvaVar.k * tvaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer b() {
        boolean z;
        tva tvaVar = this.i;
        if (tvaVar != null) {
            rva rvaVar = tvaVar.i;
            int i = tvaVar.b;
            boolean z2 = true;
            if (tvaVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            u4f.p(z);
            int o = rvaVar.o() * tvaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                if (tvaVar.k < 0) {
                    z2 = false;
                }
                u4f.p(z2);
                int min = Math.min(byteBuffer.remaining() / (rvaVar.o() * i), tvaVar.k);
                rvaVar.b(min, byteBuffer);
                tvaVar.k -= min;
                System.arraycopy(rvaVar.h(), min * i, rvaVar.h(), 0, tvaVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = s30.a;
        return byteBuffer2;
    }

    @Override
    public final void c(q30 q30Var) {
        boolean z;
        if (isActive()) {
            o30 o30Var = this.d;
            this.f = o30Var;
            o30 o30Var2 = this.e;
            this.g = o30Var2;
            if (this.h) {
                int i = o30Var.a;
                int i2 = o30Var.b;
                float f = this.b;
                float f2 = this.c;
                int i3 = o30Var2.a;
                if (o30Var.c == 4) {
                    z = true;
                } else {
                    z = false;
                }
                this.i = new tva(i, i2, f, f2, i3, z);
            } else {
                tva tvaVar = this.i;
                if (tvaVar != null) {
                    tvaVar.j = 0;
                    tvaVar.k = 0;
                    tvaVar.l = 0;
                    tvaVar.m = 0;
                    tvaVar.n = 0;
                    tvaVar.o = 0;
                    tvaVar.p = 0;
                    tvaVar.q = 0.0d;
                    tvaVar.i.flush();
                }
            }
        }
        this.k = s30.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override
    public final void d(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        tva tvaVar = this.i;
        tvaVar.getClass();
        this.l += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = tvaVar.b;
        rva rvaVar = tvaVar.i;
        int o = remaining / (rvaVar.o() * i);
        rvaVar.p(o);
        rvaVar.a(remaining, byteBuffer);
        tvaVar.j += o;
        tvaVar.b();
    }

    @Override
    public final o30 e(o30 o30Var) {
        int i = o30Var.c;
        if (i != 2 && i != 4) {
            throw new r30(o30Var);
        }
        int i2 = o30Var.a;
        this.d = o30Var;
        o30 o30Var2 = new o30(i2, o30Var.b, i);
        this.e = o30Var2;
        this.h = true;
        return o30Var2;
    }

    @Override
    public final void f() {
        int i;
        tva tvaVar = this.i;
        if (tvaVar != null) {
            int i2 = tvaVar.j;
            float f = tvaVar.c;
            float f2 = tvaVar.d;
            int i3 = tvaVar.k + ((int) (((((((i2 - i) / (f / f2)) + tvaVar.o) + tvaVar.q) + tvaVar.l) / (tvaVar.e * f2)) + 0.5d));
            tvaVar.q = 0.0d;
            rva rvaVar = tvaVar.i;
            int i4 = tvaVar.h << 1;
            rvaVar.p(i2 + i4);
            rvaVar.c(i2 * tvaVar.b, i4);
            tvaVar.j += i4;
            tvaVar.b();
            if (tvaVar.k > i3) {
                tvaVar.k = Math.max(i3, 0);
            }
            tvaVar.j = 0;
            tvaVar.o = 0;
            tvaVar.l = 0;
        }
        this.n = true;
    }

    @Override
    public final long g(long j) {
        if (this.m >= 1024) {
            long j2 = this.l;
            tva tvaVar = this.i;
            tvaVar.getClass();
            long o = j2 - (tvaVar.i.o() * (tvaVar.j * tvaVar.b));
            int i = this.g.a;
            int i2 = this.f.a;
            long j3 = this.m;
            if (i == i2) {
                return dkc.b0(j, j3, o, RoundingMode.DOWN);
            }
            return dkc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
        o30 o30Var = o30.e;
        this.d = o30Var;
        this.e = o30Var;
        this.f = o30Var;
        this.g = o30Var;
        ByteBuffer byteBuffer = s30.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
