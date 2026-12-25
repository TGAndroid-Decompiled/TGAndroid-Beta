package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class a3b implements h50 {
    public long b;
    public long c;
    public d50 d;
    public d50 e;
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
                tjf.q(z);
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
        this.h = h50.a;
        return byteBuffer;
    }

    @Override
    public final void e(f50 f50Var) {
        d50 d50Var = this.e;
        this.d = d50Var;
        long j = this.c;
        this.b = j;
        this.j = swc.s(d50Var.a, j);
        this.i = 0L;
        ByteBuffer byteBuffer = h50.a;
        this.g = byteBuffer;
        this.f = byteBuffer;
        this.h = byteBuffer;
        boolean z = false;
        this.k = false;
        tjf.q((!isActive() || f50Var.a == 0) ? true : true);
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
    public final d50 g(d50 d50Var) {
        if (swc.P(d50Var.c)) {
            this.e = d50Var;
            return d50Var;
        }
        throw new g50(d50Var);
    }

    @Override
    public final void h() {
        this.k = true;
    }

    @Override
    public final boolean isActive() {
        if (!this.d.equals(d50.e) && this.b != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final void reset() {
        d50 d50Var = d50.e;
        this.e = d50Var;
        this.d = d50Var;
        this.j = 0L;
        this.b = -9223372036854775807L;
        this.c = -9223372036854775807L;
        this.i = 0L;
        ByteBuffer byteBuffer = h50.a;
        this.g = byteBuffer;
        this.f = byteBuffer;
        this.k = false;
    }

    @Override
    public final long i(long j) {
        return j;
    }
}
