package defpackage;

import java.util.ArrayList;
public final class dh9 extends fh9 implements j83 {
    public final t4a f;

    public dh9(er4 er4Var, ks5 ks5Var, t4a t4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(er4Var, ks5Var, t4aVar, arrayList, arrayList2, arrayList3);
        this.f = t4aVar;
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
        t4a t4aVar = this.f;
        if (t4aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = t4aVar.c(j, j2) + t4aVar.d(j, j2);
        return (t4aVar.f(c, j) + t4aVar.h(c)) - t4aVar.i;
    }

    @Override
    public final x79 v(long j) {
        return this.f.i(this, j);
    }

    @Override
    public final long w(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override
    public final j83 b() {
        return this;
    }
}
