package defpackage;
public final class k86 extends i86 {
    public final s86 e;
    public final l86 f;
    public final ml2 h;
    public final Object n;

    public k86(s86 s86Var, l86 l86Var, ml2 ml2Var, Object obj) {
        this.e = s86Var;
        this.f = l86Var;
        this.h = ml2Var;
        this.n = obj;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        ml2 ml2Var = this.h;
        ml2 E = s86.E(ml2Var);
        s86 s86Var = this.e;
        l86 l86Var = this.f;
        Object obj = this.n;
        if (E == null || !s86Var.O(l86Var, E, obj)) {
            l86Var.a.c(new kk6(2), 2);
            ml2 E2 = s86.E(ml2Var);
            if (E2 != null && s86Var.O(l86Var, E2, obj)) {
                return;
            }
            s86Var.f(s86Var.p(l86Var, obj));
        }
    }
}
