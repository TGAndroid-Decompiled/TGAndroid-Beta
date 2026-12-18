package defpackage;
public final class tx0 implements v42, h35, wd {
    public final ty0 a;

    public tx0(ty0 ty0Var) {
        this.a = ty0Var;
    }

    @Override
    public final void d(boolean z) {
        ty0 ty0Var = this.a;
        if (ty0Var.i0 && z) {
            return;
        }
        ty0Var.m(true);
    }

    @Override
    public final Object m(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.f.getKeyboardHeight() >= cm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void p(ee eeVar, int i) {
        this.a.m(false);
    }
}
