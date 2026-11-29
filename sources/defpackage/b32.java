package defpackage;
public final class b32 implements fe, i32, fw4 {
    public final k32 a;

    public b32(k32 k32Var) {
        this.a = k32Var;
    }

    @Override
    public final void d(boolean z) {
        k32 k32Var = this.a;
        if (!k32Var.O()) {
            k32Var.K.d(0.0f);
        }
    }

    @Override
    public final Object j(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.b.o3.getKeyboardHeight() >= hm.L(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void v(ie ieVar, int i) {
        this.a.b.dismiss();
    }
}
