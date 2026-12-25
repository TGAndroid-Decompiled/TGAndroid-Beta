package defpackage;

import java.util.ArrayList;
public final class ls9 extends ns9 implements mb3 {
    public final sga f;

    public ls9(gx4 gx4Var, x06 x06Var, sga sgaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(gx4Var, x06Var, sgaVar, arrayList, arrayList2, arrayList3);
        this.f = sgaVar;
    }

    @Override
    public final long A0(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override
    public final long K(long j, long j2) {
        sga sgaVar = this.f;
        if (sgaVar.f != null) {
            return -9223372036854775807L;
        }
        long c = sgaVar.c(j, j2) + sgaVar.d(j, j2);
        return (sgaVar.f(c, j) + sgaVar.h(c)) - sgaVar.i;
    }

    @Override
    public final ij9 M(long j) {
        return this.f.i(this, j);
    }

    @Override
    public final long O1() {
        return this.f.d;
    }

    @Override
    public final long W1(long j) {
        return this.f.e(j);
    }

    @Override
    public final long Y1(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override
    public final long d(long j) {
        return this.f.h(j);
    }

    @Override
    public final long l(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override
    public final long u(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override
    public final boolean v1() {
        return this.f.j();
    }

    @Override
    public final mb3 b() {
        return this;
    }
}
