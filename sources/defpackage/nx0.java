package defpackage;
public final class nx0 implements o32, g05, re {
    public final ny0 a;

    public nx0(ny0 ny0Var) {
        this.a = ny0Var;
    }

    @Override
    public final void d(boolean z) {
        ny0 ny0Var = this.a;
        if (ny0Var.i0 && z) {
            return;
        }
        ny0Var.m(true);
    }

    @Override
    public final Object k(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.f.getKeyboardHeight() >= nm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void u(ze zeVar, int i) {
        this.a.m(false);
    }
}
