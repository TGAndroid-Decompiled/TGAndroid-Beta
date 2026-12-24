package defpackage;

import java.util.ArrayList;
public final class rm9 extends tm9 implements z83 {
    public final eaa f;

    public rm9(is4 is4Var, lv5 lv5Var, eaa eaaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(is4Var, lv5Var, eaaVar, arrayList, arrayList2, arrayList3);
        this.f = eaaVar;
    }

    @Override
    public final long I(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override
    public final boolean I1() {
        return this.f.j();
    }

    @Override
    public final long K0(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override
    public final long R(long j, long j2) {
        eaa eaaVar = this.f;
        if (eaaVar.f != null) {
            return -9223372036854775807L;
        }
        long c = eaaVar.c(j, j2) + eaaVar.d(j, j2);
        return (eaaVar.f(c, j) + eaaVar.h(c)) - eaaVar.i;
    }

    @Override
    public final od9 T(long j) {
        return this.f.i(this, j);
    }

    @Override
    public final long a(long j) {
        return this.f.h(j);
    }

    @Override
    public final long c2() {
        return this.f.d;
    }

    @Override
    public final long l2(long j) {
        return this.f.e(j);
    }

    @Override
    public final long n2(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override
    public final long x(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override
    public final z83 c() {
        return this;
    }
}
