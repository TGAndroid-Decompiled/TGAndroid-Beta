package defpackage;
public final class f22 implements fd, m22, fw4 {
    public final o22 a;

    public f22(o22 o22Var) {
        this.a = o22Var;
    }

    @Override
    public final void d(boolean z) {
        o22 o22Var = this.a;
        if (!o22Var.O()) {
            o22Var.K.d(0.0f);
        }
    }

    @Override
    public final Object k(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.b.o3.getKeyboardHeight() >= hl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void u(id idVar, int i) {
        this.a.b.dismiss();
    }
}
