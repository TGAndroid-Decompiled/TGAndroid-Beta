package defpackage;

import java.util.ArrayList;
public final class gg9 extends ig9 implements v63 {
    public final k3a f;

    public gg9(qq4 qq4Var, vr5 vr5Var, k3a k3aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(qq4Var, vr5Var, k3aVar, arrayList, arrayList2, arrayList3);
        this.f = k3aVar;
    }

    @Override
    public final boolean F() {
        return this.f.j();
    }

    @Override
    public final long a(long j) {
        return this.f.h(j);
    }

    @Override
    public final long g0() {
        return this.f.d;
    }

    @Override
    public final long m(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override
    public final long n(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override
    public final long o(long j, long j2) {
        k3a k3aVar = this.f;
        if (k3aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = k3aVar.c(j, j2) + k3aVar.d(j, j2);
        return (k3aVar.f(c, j) + k3aVar.h(c)) - k3aVar.i;
    }

    @Override
    public final long q0(long j) {
        return this.f.e(j);
    }

    @Override
    public final n79 r(long j) {
        return this.f.i(this, j);
    }

    @Override
    public final long r0(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override
    public final long y(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override
    public final v63 c() {
        return this;
    }
}
