package defpackage;
public final class j32 implements nd, q32, xx4 {
    public final s32 a;

    public j32(s32 s32Var) {
        this.a = s32Var;
    }

    @Override
    public final void c(boolean z) {
        s32 s32Var = this.a;
        if (!s32Var.c0()) {
            s32Var.U.d(0.0f);
        }
    }

    @Override
    public final Object j(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.d.y2.getKeyboardHeight() >= pl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void n(qd qdVar, int i) {
        this.a.d.dismiss();
    }
}
