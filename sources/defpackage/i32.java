package defpackage;
public final class i32 implements md, p32, wx4 {
    public final r32 a;

    public i32(r32 r32Var) {
        this.a = r32Var;
    }

    @Override
    public final void c(boolean z) {
        r32 r32Var = this.a;
        if (!r32Var.c0()) {
            r32Var.U.d(0.0f);
        }
    }

    @Override
    public final Object j(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.d.y2.getKeyboardHeight() >= ol.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void n(pd pdVar, int i) {
        this.a.d.dismiss();
    }
}
