package defpackage;
public final class r32 implements vd, y32, py4 {
    public final a42 a;

    public r32(a42 a42Var) {
        this.a = a42Var;
    }

    @Override
    public final void e(boolean z) {
        a42 a42Var = this.a;
        if (!a42Var.c0()) {
            a42Var.U.d(0.0f);
        }
    }

    @Override
    public final Object h(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.d.y2.getKeyboardHeight() >= bm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void m(de deVar, int i) {
        this.a.d.dismiss();
    }
}
