package defpackage;
public final class nub extends pub {
    public final byte g;
    public final Object h;

    public nub(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                t69 t69Var = (t69) obj;
                t69Var.U = false;
                t69Var.invalidate();
                return;
            case 1:
                jm8 w = ((nvb) obj).w();
                if (w != null) {
                    w.W(true);
                    return;
                }
                return;
            default:
                yg0 yg0Var = (yg0) obj;
                yg0Var.post(new tsb(yg0Var, (byte) 4));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                t69 t69Var = (t69) obj;
                t69Var.U = true;
                t69Var.invalidate();
                return;
            case 1:
                jm8 w = ((nvb) obj).w();
                if (w != null) {
                    w.W(false);
                }
                ql8 ql8Var = this.f;
                if (ql8Var != null) {
                    ql8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                ((yg0) obj).setVisibility(0);
                return;
        }
    }
}
