package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class m2b implements g40 {
    public long b;
    public long c;
    public c40 d;
    public c40 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public ByteBuffer h;
    public long i;
    public long j;
    public boolean k;

    @Override
    public final boolean c() {
        if (this.k && this.i >= this.j && !this.h.hasRemaining()) {
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer d() {
        boolean z;
        if (this.k && !this.h.hasRemaining()) {
            long j = this.i;
            long j2 = this.j;
            if (j < j2) {
                long j3 = (j2 - j) * this.d.d;
                if (j3 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                nif.q(z);
                if (this.g.capacity() == 0) {
                    this.g = ByteBuffer.allocateDirect(this.d.d << 12).order(ByteOrder.nativeOrder());
                }
                this.g.clear();
                if (j3 < this.g.capacity()) {
                    this.g.limit((int) j3);
                }
                this.i += this.g.remaining() / this.d.d;
                return this.g;
            }
        }
        ByteBuffer byteBuffer = this.h;
        this.h = g40.a;
        return byteBuffer;
    }

    @Override
    public final void e(e40 e40Var) {
        c40 c40Var = this.e;
        this.d = c40Var;
        long j = this.c;
        this.b = j;
        this.j = ovc.s(c40Var.a, j);
        this.i = 0L;
        ByteBuffer byteBuffer = g40.a;
        this.g = byteBuffer;
        this.f = byteBuffer;
        this.h = byteBuffer;
        boolean z = false;
        this.k = false;
        nif.q((!isActive() || e40Var.a == 0) ? true : true);
    }

    @Override
    public final void f(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        this.i += byteBuffer.remaining() / this.d.d;
        int remaining = byteBuffer.remaining();
        if (this.f.capacity() < remaining) {
            this.f = ByteBuffer.allocateDirect(remaining).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        this.f.put(byteBuffer).flip();
        this.h = this.f;
    }

    @Override
    public final c40 g(c40 c40Var) {
        if (ovc.P(c40Var.c)) {
            this.e = c40Var;
            return c40Var;
        }
        throw new f40(c40Var);
    }

    @Override
    public final void h() {
        this.k = true;
    }

    @Override
    public final boolean isActive() {
        if (!this.d.equals(c40.e) && this.b != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final void reset() {
        c40 c40Var = c40.e;
        this.e = c40Var;
        this.d = c40Var;
        this.j = 0L;
        this.b = -9223372036854775807L;
        this.c = -9223372036854775807L;
        this.i = 0L;
        ByteBuffer byteBuffer = g40.a;
        this.g = byteBuffer;
        this.f = byteBuffer;
        this.k = false;
    }

    @Override
    public final long i(long j) {
        return j;
    }
}
