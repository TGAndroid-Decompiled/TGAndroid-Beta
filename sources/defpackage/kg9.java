package defpackage;

import java.util.ArrayList;
public final class kg9 extends mg9 implements p73 {
    public final z3a f;

    public kg9(jq4 jq4Var, or5 or5Var, z3a z3aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(jq4Var, or5Var, z3aVar, arrayList, arrayList2, arrayList3);
        this.f = z3aVar;
    }

    @Override
    public final a79 A(long j) {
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
        z3a z3aVar = this.f;
        if (z3aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = z3aVar.c(j, j2) + z3aVar.d(j, j2);
        return (z3aVar.f(c, j) + z3aVar.h(c)) - z3aVar.i;
    }

    @Override
    public final p73 b() {
        return this;
    }
}
