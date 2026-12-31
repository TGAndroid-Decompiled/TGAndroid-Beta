package defpackage;
public final class p58 implements hx2 {
    public final jo1 a;

    public p58(jo1 jo1Var) {
        this.a = jo1Var;
    }

    @Override
    public final ux2 getContext() {
        return c44.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof oi9;
        jo1 jo1Var = this.a;
        if (z) {
            jo1Var.a(null, ((oi9) obj).a);
        } else {
            jo1Var.a(obj, null);
        }
    }
}
