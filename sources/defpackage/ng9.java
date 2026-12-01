package defpackage;

import java.util.ArrayList;
public final class ng9 extends pg9 implements p73 {
    public final c4a f;

    public ng9(kq4 kq4Var, pr5 pr5Var, c4a c4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(kq4Var, pr5Var, c4aVar, arrayList, arrayList2, arrayList3);
        this.f = c4aVar;
    }

    @Override
    public final d79 A(long j) {
        return this.f.i(this, j);
    }

    @Override
    public final long K(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override
    public final boolean U() {
        return this.f.j();
    }

    @Override
    public final long Z() {
        return this.f.d;
    }

    @Override
    public final long b0(long j) {
        return this.f.e(j);
    }

    @Override
    public final long f(long j) {
        return this.f.h(j);
    }

    @Override
    public final long g0(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override
    public final long j(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override
    public final long l(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override
    public final long v(long j, long j2) {
        c4a c4aVar = this.f;
        if (c4aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = c4aVar.c(j, j2) + c4aVar.d(j, j2);
        return (c4aVar.f(c, j) + c4aVar.h(c)) - c4aVar.i;
    }

    @Override
    public final p73 b() {
        return this;
    }
}
