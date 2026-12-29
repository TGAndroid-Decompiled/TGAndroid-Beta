package defpackage;
public final class i32 implements re, o32, g05 {
    public final q32 a;

    public i32(q32 q32Var) {
        this.a = q32Var;
    }

    @Override
    public final void d(boolean z) {
        q32 q32Var = this.a;
        if (!q32Var.d0()) {
            q32Var.a0.d(0.0f);
        }
    }

    @Override
    public final Object k(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.d.B2.getKeyboardHeight() >= nm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void u(ze zeVar, int i) {
        this.a.d.dismiss();
    }
}
