package defpackage;
public final class iw0 implements c32, bx4, ed {
    public final ix0 a;

    public iw0(ix0 ix0Var) {
        this.a = ix0Var;
    }

    @Override
    public final void c(boolean z) {
        ix0 ix0Var = this.a;
        if (ix0Var.f0 && z) {
            return;
        }
        ix0Var.m(true);
    }

    @Override
    public final Object i(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.f.getKeyboardHeight() >= gl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void r(hd hdVar, int i) {
        this.a.m(false);
    }
}
