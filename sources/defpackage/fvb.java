package defpackage;
public final class fvb extends hvb {
    public final byte g;
    public final Object h;

    public fvb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                n79 n79Var = (n79) obj;
                n79Var.U = false;
                n79Var.invalidate();
                return;
            case 1:
                fn8 x = ((ewb) obj).x();
                if (x != null) {
                    x.W(true);
                    return;
                }
                return;
            default:
                vg0 vg0Var = (vg0) obj;
                vg0Var.post(new oub(vg0Var, (byte) 2));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                n79 n79Var = (n79) obj;
                n79Var.U = true;
                n79Var.invalidate();
                return;
            case 1:
                fn8 x = ((ewb) obj).x();
                if (x != null) {
                    x.W(false);
                }
                mm8 mm8Var = this.f;
                if (mm8Var != null) {
                    mm8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                ((vg0) obj).setVisibility(0);
                return;
        }
    }
}
