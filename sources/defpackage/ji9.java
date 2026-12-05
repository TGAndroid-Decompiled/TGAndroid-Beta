package defpackage;

import java.util.ArrayList;
public final class ji9 extends li9 implements i83 {
    public final b6a f;

    public ji9(mr4 mr4Var, rs5 rs5Var, b6a b6aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(mr4Var, rs5Var, b6aVar, arrayList, arrayList2, arrayList3);
        this.f = b6aVar;
    }

    @Override
    public final long C(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override
    public final boolean N() {
        return this.f.j();
    }

    @Override
    public final long S() {
        return this.f.d;
    }

    @Override
    public final long W(long j) {
        return this.f.e(j);
    }

    @Override
    public final long Y(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override
    public final long f(long j) {
        return this.f.h(j);
    }

    @Override
    public final long k(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override
    public final long l(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override
    public final long u(long j, long j2) {
        b6a b6aVar = this.f;
        if (b6aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = b6aVar.c(j, j2) + b6aVar.d(j, j2);
        return (b6aVar.f(c, j) + b6aVar.h(c)) - b6aVar.i;
    }

    @Override
    public final g99 v(long j) {
        return this.f.i(this, j);
    }

    @Override
    public final i83 b() {
        return this;
    }
}
