package defpackage;

import java.util.List;
public final class dt2 implements nfa {
    public final nfa a;
    public final ys5 b;

    public dt2(nfa nfaVar, List list) {
        this.a = nfaVar;
        this.b = ys5.q(list);
    }

    @Override
    public final boolean e() {
        return this.a.e();
    }

    @Override
    public final long g() {
        return this.a.g();
    }

    @Override
    public final boolean r(nf6 nf6Var) {
        return this.a.r(nf6Var);
    }

    @Override
    public final long s() {
        return this.a.s();
    }

    @Override
    public final void t(long j) {
        this.a.t(j);
    }
}
