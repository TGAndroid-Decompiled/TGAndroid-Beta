package defpackage;
public final class f52 implements ve, l52, g45 {
    public final n52 a;

    public f52(n52 n52Var) {
        this.a = n52Var;
    }

    @Override
    public final void e(boolean z) {
        n52 n52Var = this.a;
        if (!n52Var.c0()) {
            n52Var.a0.d(0.0f);
        }
    }

    @Override
    public final Object k(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.d.B2.getKeyboardHeight() >= an.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void o(df dfVar, int i) {
        this.a.d.dismiss();
    }
}
