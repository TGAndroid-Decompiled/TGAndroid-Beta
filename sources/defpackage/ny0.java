package defpackage;
public final class ny0 implements l52, g45, ve {
    public final nz0 a;

    public ny0(nz0 nz0Var) {
        this.a = nz0Var;
    }

    @Override
    public final void e(boolean z) {
        nz0 nz0Var = this.a;
        if (nz0Var.i0 && z) {
            return;
        }
        nz0Var.m(true);
    }

    @Override
    public final Object k(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.f.getKeyboardHeight() >= an.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void o(df dfVar, int i) {
        this.a.m(false);
    }
}
