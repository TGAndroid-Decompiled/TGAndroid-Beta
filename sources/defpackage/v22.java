package defpackage;
public final class v22 implements ed, c32, bx4 {
    public final e32 a;

    public v22(e32 e32Var) {
        this.a = e32Var;
    }

    @Override
    public final void c(boolean z) {
        e32 e32Var = this.a;
        if (!e32Var.c0()) {
            e32Var.U.d(0.0f);
        }
    }

    @Override
    public final Object j(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.d.y2.getKeyboardHeight() >= gl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void r(hd hdVar, int i) {
        this.a.d.dismiss();
    }
}
