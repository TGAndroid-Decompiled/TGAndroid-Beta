package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class k7b implements f50 {
    public final boolean b;
    public int c;
    public float d = 1.0f;
    public float e = 1.0f;
    public b50 f;
    public b50 g;
    public b50 h;
    public b50 i;
    public boolean j;
    public j7b k;
    public ByteBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    public k7b(boolean z) {
        b50 b50Var = b50.e;
        this.f = b50Var;
        this.g = b50Var;
        this.h = b50Var;
        this.i = b50Var;
        ByteBuffer byteBuffer = f50.a;
        this.l = byteBuffer;
        this.m = byteBuffer;
        this.c = -1;
        this.b = z;
    }

    @Override
    public final boolean c() {
        boolean z;
        if (this.p) {
            j7b j7bVar = this.k;
            if (j7bVar != null) {
                if (j7bVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                i4h.q(z);
                if (j7bVar.i.o() * j7bVar.k * j7bVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer d() {
        boolean z;
        j7b j7bVar = this.k;
        if (j7bVar != null) {
            h7b h7bVar = j7bVar.i;
            int i = j7bVar.b;
            boolean z2 = true;
            if (j7bVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            i4h.q(z);
            int o = h7bVar.o() * j7bVar.k * i;
            if (o > 0) {
                if (this.l.capacity() < o) {
                    this.l = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.l.clear();
                }
                ByteBuffer byteBuffer = this.l;
                if (j7bVar.k < 0) {
                    z2 = false;
                }
                i4h.q(z2);
                int min = Math.min(byteBuffer.remaining() / (h7bVar.o() * i), j7bVar.k);
                h7bVar.c(min, byteBuffer);
                j7bVar.k -= min;
                System.arraycopy(h7bVar.h(), min * i, h7bVar.h(), 0, j7bVar.k * i);
                this.l.flip();
                this.o += o;
                this.m = this.l;
            }
        }
        ByteBuffer byteBuffer2 = this.m;
        this.m = f50.a;
        return byteBuffer2;
    }

    @Override
    public final void e(d50 d50Var) {
        boolean z;
        if (isActive()) {
            b50 b50Var = this.f;
            this.h = b50Var;
            b50 b50Var2 = this.g;
            this.i = b50Var2;
            if (this.j) {
                int i = b50Var.a;
                int i2 = b50Var.b;
                float f = this.d;
                float f2 = this.e;
                int i3 = b50Var2.a;
                if (b50Var.c == 4) {
                    z = true;
                } else {
                    z = false;
                }
                this.k = new j7b(i, i2, f, f2, i3, z);
            } else {
                j7b j7bVar = this.k;
                if (j7bVar != null) {
                    j7bVar.j = 0;
                    j7bVar.k = 0;
                    j7bVar.l = 0;
                    j7bVar.m = 0;
                    j7bVar.n = 0;
                    j7bVar.o = 0;
                    j7bVar.p = 0;
                    j7bVar.q = 0.0d;
                    j7bVar.i.flush();
                }
            }
        }
        this.m = f50.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override
    public final void f(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        j7b j7bVar = this.k;
        j7bVar.getClass();
        this.n += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = j7bVar.b;
        h7b h7bVar = j7bVar.i;
        int o = remaining / (h7bVar.o() * i);
        h7bVar.p(o);
        h7bVar.a(remaining, byteBuffer);
        j7bVar.j += o;
        j7bVar.b();
    }

    @Override
    public final b50 g(b50 b50Var) {
        int i = b50Var.c;
        if (i != 2 && i != 4) {
            throw new e50(b50Var);
        }
        int i2 = this.c;
        if (i2 == -1) {
            i2 = b50Var.a;
        }
        this.f = b50Var;
        b50 b50Var2 = new b50(i2, b50Var.b, b50Var.c);
        this.g = b50Var2;
        this.j = true;
        return b50Var2;
    }

    @Override
    public final void h() {
        int i;
        j7b j7bVar = this.k;
        if (j7bVar != null) {
            int i2 = j7bVar.j;
            float f = j7bVar.c;
            float f2 = j7bVar.d;
            int i3 = j7bVar.k + ((int) (((((((i2 - i) / (f / f2)) + j7bVar.o) + j7bVar.q) + j7bVar.l) / (j7bVar.e * f2)) + 0.5d));
            j7bVar.q = 0.0d;
            h7b h7bVar = j7bVar.i;
            int i4 = j7bVar.h << 1;
            h7bVar.p(i2 + i4);
            h7bVar.d(i2 * j7bVar.b, i4);
            j7bVar.j += i4;
            j7bVar.b();
            if (j7bVar.k > i3) {
                j7bVar.k = Math.max(i3, 0);
            }
            j7bVar.j = 0;
            j7bVar.o = 0;
            j7bVar.l = 0;
        }
        this.p = true;
    }

    @Override
    public final long i(long j) {
        if (this.o >= 1024) {
            long j2 = this.n;
            j7b j7bVar = this.k;
            j7bVar.getClass();
            long o = j2 - (j7bVar.i.o() * (j7bVar.j * j7bVar.b));
            int i = this.i.a;
            int i2 = this.h.a;
            long j3 = this.o;
            if (i == i2) {
                return ghe.g0(j, j3, o, RoundingMode.DOWN);
            }
            return ghe.g0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
        b50 b50Var = b50.e;
        this.f = b50Var;
        this.g = b50Var;
        this.h = b50Var;
        this.i = b50Var;
        ByteBuffer byteBuffer = f50.a;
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
