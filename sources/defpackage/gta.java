package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class gta implements z20 {
    public float b;
    public float c;
    public v20 d;
    public v20 e;
    public v20 f;
    public v20 g;
    public boolean h;
    public fta i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override
    public final boolean a() {
        boolean z;
        if (this.n) {
            fta ftaVar = this.i;
            if (ftaVar != null) {
                if (ftaVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                y1f.p(z);
                if (ftaVar.i.o() * ftaVar.k * ftaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer b() {
        boolean z;
        fta ftaVar = this.i;
        if (ftaVar != null) {
            dta dtaVar = ftaVar.i;
            int i = ftaVar.b;
            boolean z2 = true;
            if (ftaVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            y1f.p(z);
            int o = dtaVar.o() * ftaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                if (ftaVar.k < 0) {
                    z2 = false;
                }
                y1f.p(z2);
                int min = Math.min(byteBuffer.remaining() / (dtaVar.o() * i), ftaVar.k);
                dtaVar.b(min, byteBuffer);
                ftaVar.k -= min;
                System.arraycopy(dtaVar.h(), min * i, dtaVar.h(), 0, ftaVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = z20.a;
        return byteBuffer2;
    }

    @Override
    public final void c(x20 x20Var) {
        boolean z;
        if (isActive()) {
            v20 v20Var = this.d;
            this.f = v20Var;
            v20 v20Var2 = this.e;
            this.g = v20Var2;
            if (this.h) {
                int i = v20Var.a;
                int i2 = v20Var.b;
                float f = this.b;
                float f2 = this.c;
                int i3 = v20Var2.a;
                if (v20Var.c == 4) {
                    z = true;
                } else {
                    z = false;
                }
                this.i = new fta(i, i2, f, f2, i3, z);
            } else {
                fta ftaVar = this.i;
                if (ftaVar != null) {
                    ftaVar.j = 0;
                    ftaVar.k = 0;
                    ftaVar.l = 0;
                    ftaVar.m = 0;
                    ftaVar.n = 0;
                    ftaVar.o = 0;
                    ftaVar.p = 0;
                    ftaVar.q = 0.0d;
                    ftaVar.i.flush();
                }
            }
        }
        this.k = z20.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override
    public final void d(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        fta ftaVar = this.i;
        ftaVar.getClass();
        this.l += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = ftaVar.b;
        dta dtaVar = ftaVar.i;
        int o = remaining / (dtaVar.o() * i);
        dtaVar.p(o);
        dtaVar.a(remaining, byteBuffer);
        ftaVar.j += o;
        ftaVar.b();
    }

    @Override
    public final v20 e(v20 v20Var) {
        int i = v20Var.c;
        if (i != 2 && i != 4) {
            throw new y20(v20Var);
        }
        int i2 = v20Var.a;
        this.d = v20Var;
        v20 v20Var2 = new v20(i2, v20Var.b, i);
        this.e = v20Var2;
        this.h = true;
        return v20Var2;
    }

    @Override
    public final void f() {
        int i;
        fta ftaVar = this.i;
        if (ftaVar != null) {
            int i2 = ftaVar.j;
            float f = ftaVar.c;
            float f2 = ftaVar.d;
            int i3 = ftaVar.k + ((int) (((((((i2 - i) / (f / f2)) + ftaVar.o) + ftaVar.q) + ftaVar.l) / (ftaVar.e * f2)) + 0.5d));
            ftaVar.q = 0.0d;
            dta dtaVar = ftaVar.i;
            int i4 = ftaVar.h << 1;
            dtaVar.p(i2 + i4);
            dtaVar.c(i2 * ftaVar.b, i4);
            ftaVar.j += i4;
            ftaVar.b();
            if (ftaVar.k > i3) {
                ftaVar.k = Math.max(i3, 0);
            }
            ftaVar.j = 0;
            ftaVar.o = 0;
            ftaVar.l = 0;
        }
        this.n = true;
    }

    @Override
    public final long g(long j) {
        if (this.m >= 1024) {
            long j2 = this.l;
            fta ftaVar = this.i;
            ftaVar.getClass();
            long o = j2 - (ftaVar.i.o() * (ftaVar.j * ftaVar.b));
            int i = this.g.a;
            int i2 = this.f.a;
            long j3 = this.m;
            if (i == i2) {
                return mhc.b0(j, j3, o, RoundingMode.DOWN);
            }
            return mhc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
        v20 v20Var = v20.e;
        this.d = v20Var;
        this.e = v20Var;
        this.f = v20Var;
        this.g = v20Var;
        ByteBuffer byteBuffer = z20.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
