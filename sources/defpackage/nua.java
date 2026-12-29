package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class nua implements q40 {
    public long b;
    public long c;
    public m40 d;
    public m40 e;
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
                wyh.q(z);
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
        this.h = q40.a;
        return byteBuffer;
    }

    @Override
    public final void e(o40 o40Var) {
        m40 m40Var = this.e;
        this.d = m40Var;
        long j = this.c;
        this.b = j;
        this.j = lbf.s(m40Var.a, j);
        this.i = 0L;
        ByteBuffer byteBuffer = q40.a;
        this.g = byteBuffer;
        this.f = byteBuffer;
        this.h = byteBuffer;
        boolean z = false;
        this.k = false;
        wyh.q((!isActive() || o40Var.a == 0) ? true : true);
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
    public final m40 g(m40 m40Var) {
        if (lbf.P(m40Var.c)) {
            this.e = m40Var;
            return m40Var;
        }
        throw new p40(m40Var);
    }

    @Override
    public final void h() {
        this.k = true;
    }

    @Override
    public final boolean isActive() {
        if (!this.d.equals(m40.e) && this.b != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final void reset() {
        m40 m40Var = m40.e;
        this.e = m40Var;
        this.d = m40Var;
        this.j = 0L;
        this.b = -9223372036854775807L;
        this.c = -9223372036854775807L;
        this.i = 0L;
        ByteBuffer byteBuffer = q40.a;
        this.g = byteBuffer;
        this.f = byteBuffer;
        this.k = false;
    }

    @Override
    public final long i(long j) {
        return j;
    }
}
