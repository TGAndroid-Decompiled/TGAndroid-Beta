package defpackage;

import java.util.ArrayList;
public final class ce9 extends ee9 implements s63 {
    public final t1a f;

    public ce9(ip4 ip4Var, op5 op5Var, t1a t1aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(ip4Var, op5Var, t1aVar, arrayList, arrayList2, arrayList3);
        this.f = t1aVar;
    }

    @Override
    public final long I(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override
    public final boolean R() {
        return this.f.j();
    }

    @Override
    public final long V() {
        return this.f.d;
    }

    @Override
    public final long Y(long j) {
        return this.f.e(j);
    }

    @Override
    public final long a0(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override
    public final long f(long j) {
        return this.f.h(j);
    }

    @Override
    public final long j(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override
    public final long r(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override
    public final long v(long j, long j2) {
        t1a t1aVar = this.f;
        if (t1aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = t1aVar.c(j, j2) + t1aVar.d(j, j2);
        return (t1aVar.f(c, j) + t1aVar.h(c)) - t1aVar.i;
    }

    @Override
    public final v49 z(long j) {
        return this.f.i(this, j);
    }

    @Override
    public final s63 b() {
        return this;
    }
}
