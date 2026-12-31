package defpackage;
public final class cx0 implements k22, qx4, te {
    public final cy0 a;

    public cx0(cy0 cy0Var) {
        this.a = cy0Var;
    }

    @Override
    public final void d(boolean z) {
        cy0 cy0Var = this.a;
        if (cy0Var.i0 && z) {
            return;
        }
        cy0Var.m(true);
    }

    @Override
    public final Object k(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.f.getKeyboardHeight() >= pm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void q(bf bfVar, int i) {
        this.a.m(false);
    }
}
