package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class cta implements z20 {
    public float b;
    public float c;
    public v20 d;
    public v20 e;
    public v20 f;
    public v20 g;
    public boolean h;
    public bta i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override
    public final boolean a() {
        boolean z;
        if (this.n) {
            bta btaVar = this.i;
            if (btaVar != null) {
                if (btaVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                u1f.p(z);
                if (btaVar.i.o() * btaVar.k * btaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer b() {
        boolean z;
        bta btaVar = this.i;
        if (btaVar != null) {
            zsa zsaVar = btaVar.i;
            int i = btaVar.b;
            boolean z2 = true;
            if (btaVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            u1f.p(z);
            int o = zsaVar.o() * btaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                if (btaVar.k < 0) {
                    z2 = false;
                }
                u1f.p(z2);
                int min = Math.min(byteBuffer.remaining() / (zsaVar.o() * i), btaVar.k);
                zsaVar.b(min, byteBuffer);
                btaVar.k -= min;
                System.arraycopy(zsaVar.h(), min * i, zsaVar.h(), 0, btaVar.k * i);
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
                this.i = new bta(i, i2, f, f2, i3, z);
            } else {
                bta btaVar = this.i;
                if (btaVar != null) {
                    btaVar.j = 0;
                    btaVar.k = 0;
                    btaVar.l = 0;
                    btaVar.m = 0;
                    btaVar.n = 0;
                    btaVar.o = 0;
                    btaVar.p = 0;
                    btaVar.q = 0.0d;
                    btaVar.i.flush();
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
        bta btaVar = this.i;
        btaVar.getClass();
        this.l += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = btaVar.b;
        zsa zsaVar = btaVar.i;
        int o = remaining / (zsaVar.o() * i);
        zsaVar.p(o);
        zsaVar.a(remaining, byteBuffer);
        btaVar.j += o;
        btaVar.b();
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
        bta btaVar = this.i;
        if (btaVar != null) {
            int i2 = btaVar.j;
            float f = btaVar.c;
            float f2 = btaVar.d;
            int i3 = btaVar.k + ((int) (((((((i2 - i) / (f / f2)) + btaVar.o) + btaVar.q) + btaVar.l) / (btaVar.e * f2)) + 0.5d));
            btaVar.q = 0.0d;
            zsa zsaVar = btaVar.i;
            int i4 = btaVar.h << 1;
            zsaVar.p(i2 + i4);
            zsaVar.c(i2 * btaVar.b, i4);
            btaVar.j += i4;
            btaVar.b();
            if (btaVar.k > i3) {
                btaVar.k = Math.max(i3, 0);
            }
            btaVar.j = 0;
            btaVar.o = 0;
            btaVar.l = 0;
        }
        this.n = true;
    }

    @Override
    public final long g(long j) {
        if (this.m >= 1024) {
            long j2 = this.l;
            bta btaVar = this.i;
            btaVar.getClass();
            long o = j2 - (btaVar.i.o() * (btaVar.j * btaVar.b));
            int i = this.g.a;
            int i2 = this.f.a;
            long j3 = this.m;
            if (i == i2) {
                return ghc.b0(j, j3, o, RoundingMode.DOWN);
            }
            return ghc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
