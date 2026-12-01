package defpackage;
public final class ogb extends qgb {
    public final byte g;
    public final Object h;

    public ogb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                bv8 bv8Var = (bv8) obj;
                bv8Var.R = false;
                bv8Var.invalidate();
                return;
            case 1:
                ya8 w = ((ohb) obj).w();
                if (w != null) {
                    w.c0(true);
                    return;
                }
                return;
            default:
                ne0 ne0Var = (ne0) obj;
                ne0Var.post(new pbb(ne0Var, (byte) 12));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                bv8 bv8Var = (bv8) obj;
                bv8Var.R = true;
                bv8Var.invalidate();
                return;
            case 1:
                ya8 w = ((ohb) obj).w();
                if (w != null) {
                    w.c0(false);
                }
                da8 da8Var = this.f;
                if (da8Var != null) {
                    da8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                ((ne0) obj).setVisibility(0);
                return;
        }
    }
}
