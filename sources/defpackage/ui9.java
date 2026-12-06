package defpackage;

import java.util.ArrayList;
public final class ui9 extends wi9 implements n83 {
    public final l6a f;

    public ui9(or4 or4Var, ys5 ys5Var, l6a l6aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(or4Var, ys5Var, l6aVar, arrayList, arrayList2, arrayList3);
        this.f = l6aVar;
    }

    @Override
    public final long D(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override
    public final boolean N() {
        return this.f.j();
    }

    @Override
    public final long S() {
        return this.f.d;
    }

    @Override
    public final long V(long j) {
        return this.f.e(j);
    }

    @Override
    public final long W(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override
    public final long e(long j) {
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
    public final long t(long j, long j2) {
        l6a l6aVar = this.f;
        if (l6aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = l6aVar.c(j, j2) + l6aVar.d(j, j2);
        return (l6aVar.f(c, j) + l6aVar.h(c)) - l6aVar.i;
    }

    @Override
    public final p99 u(long j) {
        return this.f.i(this, j);
    }

    @Override
    public final n83 b() {
        return this;
    }
}
