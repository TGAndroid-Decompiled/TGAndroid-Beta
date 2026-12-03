package defpackage;

import java.util.ArrayList;
public final class ch9 extends eh9 implements i83 {
    public final s4a f;

    public ch9(cr4 cr4Var, is5 is5Var, s4a s4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(cr4Var, is5Var, s4aVar, arrayList, arrayList2, arrayList3);
        this.f = s4aVar;
    }

    @Override
    public final boolean H() {
        return this.f.j();
    }

    @Override
    public final long Q() {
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
    public final long o(long j, long j2) {
        s4a s4aVar = this.f;
        if (s4aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = s4aVar.c(j, j2) + s4aVar.d(j, j2);
        return (s4aVar.f(c, j) + s4aVar.h(c)) - s4aVar.i;
    }

    @Override
    public final w79 v(long j) {
        return this.f.i(this, j);
    }

    @Override
    public final long w(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override
    public final i83 b() {
        return this;
    }
}
