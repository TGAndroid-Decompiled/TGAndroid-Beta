package defpackage;

import java.util.ArrayList;
public final class lt9 extends nt9 implements ob3 {
    public final sha f;

    public lt9(ix4 ix4Var, b16 b16Var, sha shaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(ix4Var, b16Var, shaVar, arrayList, arrayList2, arrayList3);
        this.f = shaVar;
    }

    @Override
    public final long B0(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override
    public final long K(long j, long j2) {
        sha shaVar = this.f;
        if (shaVar.f != null) {
            return -9223372036854775807L;
        }
        long c = shaVar.c(j, j2) + shaVar.d(j, j2);
        return (shaVar.f(c, j) + shaVar.h(c)) - shaVar.i;
    }

    @Override
    public final ik9 M(long j) {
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
    public final boolean w1() {
        return this.f.j();
    }

    @Override
    public final ob3 b() {
        return this;
    }
}
