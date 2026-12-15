package defpackage;

import java.util.ArrayList;
public final class tk9 extends vk9 implements e93 {
    public final g8a f;

    public tk9(hs4 hs4Var, yu5 yu5Var, g8a g8aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(hs4Var, yu5Var, g8aVar, arrayList, arrayList2, arrayList3);
        this.f = g8aVar;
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
        g8a g8aVar = this.f;
        if (g8aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = g8aVar.c(j, j2) + g8aVar.d(j, j2);
        return (g8aVar.f(c, j) + g8aVar.h(c)) - g8aVar.i;
    }

    @Override
    public final pb9 V(long j) {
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
