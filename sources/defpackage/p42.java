package defpackage;
public final class p42 implements wd, v42, h35 {
    public final x42 a;

    public p42(x42 x42Var) {
        this.a = x42Var;
    }

    @Override
    public final void d(boolean z) {
        x42 x42Var = this.a;
        if (!x42Var.c0()) {
            x42Var.a0.d(0.0f);
        }
    }

    @Override
    public final Object m(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.d.B2.getKeyboardHeight() >= cm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void p(ee eeVar, int i) {
        this.a.d.dismiss();
    }
}
