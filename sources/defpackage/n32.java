package defpackage;
public final class n32 implements td, u32, ly4 {
    public final w32 a;

    public n32(w32 w32Var) {
        this.a = w32Var;
    }

    @Override
    public final void e(boolean z) {
        w32 w32Var = this.a;
        if (!w32Var.c0()) {
            w32Var.U.d(0.0f);
        }
    }

    @Override
    public final Object l(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.d.y2.getKeyboardHeight() >= ul.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void r(wd wdVar, int i) {
        this.a.d.dismiss();
    }
}
