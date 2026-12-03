package defpackage;
public final class o48 implements xy2 {
    public final oo1 a;

    public o48(oo1 oo1Var) {
        this.a = oo1Var;
    }

    @Override
    public final kz2 getContext() {
        return y44.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof rj9;
        oo1 oo1Var = this.a;
        if (z) {
            oo1Var.a(null, ((rj9) obj).a);
        } else {
            oo1Var.a(obj, null);
        }
    }
}
