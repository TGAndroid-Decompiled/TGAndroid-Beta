package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class cra implements p30 {
    public float b;
    public float c;
    public l30 d;
    public l30 e;
    public l30 f;
    public l30 g;
    public boolean h;
    public bra i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override
    public final boolean a() {
        boolean z;
        if (this.n) {
            bra braVar = this.i;
            if (braVar != null) {
                if (braVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                kze.p(z);
                if (braVar.i.o() * braVar.k * braVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer b() {
        boolean z;
        bra braVar = this.i;
        if (braVar != null) {
            zqa zqaVar = braVar.i;
            int i = braVar.b;
            boolean z2 = true;
            if (braVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            kze.p(z);
            int o = zqaVar.o() * braVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                if (braVar.k < 0) {
                    z2 = false;
                }
                kze.p(z2);
                int min = Math.min(byteBuffer.remaining() / (zqaVar.o() * i), braVar.k);
                zqaVar.b(min, byteBuffer);
                braVar.k -= min;
                System.arraycopy(zqaVar.h(), min * i, zqaVar.h(), 0, braVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = p30.a;
        return byteBuffer2;
    }

    @Override
    public final void c(n30 n30Var) {
        boolean z;
        if (isActive()) {
            l30 l30Var = this.d;
            this.f = l30Var;
            l30 l30Var2 = this.e;
            this.g = l30Var2;
            if (this.h) {
                int i = l30Var.a;
                int i2 = l30Var.b;
                float f = this.b;
                float f2 = this.c;
                int i3 = l30Var2.a;
                if (l30Var.c == 4) {
                    z = true;
                } else {
                    z = false;
                }
                this.i = new bra(i, i2, f, f2, i3, z);
            } else {
                bra braVar = this.i;
                if (braVar != null) {
                    braVar.j = 0;
                    braVar.k = 0;
                    braVar.l = 0;
                    braVar.m = 0;
                    braVar.n = 0;
                    braVar.o = 0;
                    braVar.p = 0;
                    braVar.q = 0.0d;
                    braVar.i.flush();
                }
            }
        }
        this.k = p30.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override
    public final void d(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        bra braVar = this.i;
        braVar.getClass();
        this.l += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = braVar.b;
        zqa zqaVar = braVar.i;
        int o = remaining / (zqaVar.o() * i);
        zqaVar.p(o);
        zqaVar.a(remaining, byteBuffer);
        braVar.j += o;
        braVar.b();
    }

    @Override
    public final l30 e(l30 l30Var) {
        int i = l30Var.c;
        if (i != 2 && i != 4) {
            throw new o30(l30Var);
        }
        int i2 = l30Var.a;
        this.d = l30Var;
        l30 l30Var2 = new l30(i2, l30Var.b, i);
        this.e = l30Var2;
        this.h = true;
        return l30Var2;
    }

    @Override
    public final void f() {
        int i;
        bra braVar = this.i;
        if (braVar != null) {
            int i2 = braVar.j;
            float f = braVar.c;
            float f2 = braVar.d;
            int i3 = braVar.k + ((int) (((((((i2 - i) / (f / f2)) + braVar.o) + braVar.q) + braVar.l) / (braVar.e * f2)) + 0.5d));
            braVar.q = 0.0d;
            zqa zqaVar = braVar.i;
            int i4 = braVar.h << 1;
            zqaVar.p(i2 + i4);
            zqaVar.c(i2 * braVar.b, i4);
            braVar.j += i4;
            braVar.b();
            if (braVar.k > i3) {
                braVar.k = Math.max(i3, 0);
            }
            braVar.j = 0;
            braVar.o = 0;
            braVar.l = 0;
        }
        this.n = true;
    }

    @Override
    public final long g(long j) {
        if (this.m >= 1024) {
            long j2 = this.l;
            bra braVar = this.i;
            braVar.getClass();
            long o = j2 - (braVar.i.o() * (braVar.j * braVar.b));
            int i = this.g.a;
            int i2 = this.f.a;
            long j3 = this.m;
            if (i == i2) {
                return ifc.b0(j, j3, o, RoundingMode.DOWN);
            }
            return ifc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
        l30 l30Var = l30.e;
        this.d = l30Var;
        this.e = l30Var;
        this.f = l30Var;
        this.g = l30Var;
        ByteBuffer byteBuffer = p30.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
