package defpackage;

import java.util.ArrayList;
public final class jf9 extends lf9 implements v63 {
    public final a3a f;

    public jf9(np4 np4Var, sq5 sq5Var, a3a a3aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(np4Var, sq5Var, a3aVar, arrayList, arrayList2, arrayList3);
        this.f = a3aVar;
    }

    @Override
    public final long G(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override
    public final boolean N() {
        return this.f.j();
    }

    @Override
    public final long T() {
        return this.f.d;
    }

    @Override
    public final long W(long j) {
        return this.f.e(j);
    }

    @Override
    public final long Z(long j, long j2) {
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
    public final long p(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override
    public final long s(long j, long j2) {
        a3a a3aVar = this.f;
        if (a3aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = a3aVar.c(j, j2) + a3aVar.d(j, j2);
        return (a3aVar.f(c, j) + a3aVar.h(c)) - a3aVar.i;
    }

    @Override
    public final b69 w(long j) {
        return this.f.i(this, j);
    }

    @Override
    public final v63 b() {
        return this;
    }
}
