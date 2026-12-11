package defpackage;

import java.util.ArrayList;
public final class pj9 extends rj9 implements q83 {
    public final z6a f;

    public pj9(sr4 sr4Var, bu5 bu5Var, z6a z6aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(sr4Var, bu5Var, z6aVar, arrayList, arrayList2, arrayList3);
        this.f = z6aVar;
    }

    @Override
    public final long D(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override
    public final boolean J() {
        return this.f.j();
    }

    @Override
    public final long P() {
        return this.f.d;
    }

    @Override
    public final long S(long j) {
        return this.f.e(j);
    }

    @Override
    public final long U(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override
    public final long e(long j) {
        return this.f.h(j);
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
    public final long o(long j, long j2) {
        z6a z6aVar = this.f;
        if (z6aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = z6aVar.c(j, j2) + z6aVar.d(j, j2);
        return (z6aVar.f(c, j) + z6aVar.h(c)) - z6aVar.i;
    }

    @Override
    public final la9 r(long j) {
        return this.f.i(this, j);
    }

    @Override
    public final q83 b() {
        return this;
    }
}
