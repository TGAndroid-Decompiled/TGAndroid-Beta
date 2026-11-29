package defpackage;

import java.util.ArrayList;
public final class me9 extends oe9 implements r73 {
    public final b2a f;

    public me9(np4 np4Var, kq5 kq5Var, b2a b2aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(np4Var, kq5Var, b2aVar, arrayList, arrayList2, arrayList3);
        this.f = b2aVar;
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
        b2a b2aVar = this.f;
        if (b2aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = b2aVar.c(j, j2) + b2aVar.d(j, j2);
        return (b2aVar.f(c, j) + b2aVar.h(c)) - b2aVar.i;
    }

    @Override
    public final c59 w(long j) {
        return this.f.i(this, j);
    }

    @Override
    public final r73 b() {
        return this;
    }
}
