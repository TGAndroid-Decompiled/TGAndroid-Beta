package defpackage;

import java.util.ArrayList;
public final class qk9 extends sk9 implements e93 {
    public final d8a f;

    public qk9(fs4 fs4Var, wu5 wu5Var, d8a d8aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(fs4Var, wu5Var, d8aVar, arrayList, arrayList2, arrayList3);
        this.f = d8aVar;
    }

    @Override
    public final long A0(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override
    public final long F(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override
    public final long P1() {
        return this.f.d;
    }

    @Override
    public final long T(long j, long j2) {
        d8a d8aVar = this.f;
        if (d8aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = d8aVar.c(j, j2) + d8aVar.d(j, j2);
        return (d8aVar.f(c, j) + d8aVar.h(c)) - d8aVar.i;
    }

    @Override
    public final mb9 V(long j) {
        return this.f.i(this, j);
    }

    @Override
    public final long Z1(long j) {
        return this.f.e(j);
    }

    @Override
    public final long c(long j) {
        return this.f.h(j);
    }

    @Override
    public final long g2(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override
    public final boolean i1() {
        return this.f.j();
    }

    @Override
    public final long y(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override
    public final e93 b() {
        return this;
    }
}
