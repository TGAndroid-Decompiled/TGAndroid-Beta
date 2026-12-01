package defpackage;
public final class kgb extends mgb {
    public final byte g;
    public final Object h;

    public kgb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                xu8 xu8Var = (xu8) obj;
                xu8Var.R = false;
                xu8Var.invalidate();
                return;
            case 1:
                ua8 w = ((khb) obj).w();
                if (w != null) {
                    w.c0(true);
                    return;
                }
                return;
            default:
                ne0 ne0Var = (ne0) obj;
                ne0Var.post(new lbb(ne0Var, (byte) 12));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                xu8 xu8Var = (xu8) obj;
                xu8Var.R = true;
                xu8Var.invalidate();
                return;
            case 1:
                ua8 w = ((khb) obj).w();
                if (w != null) {
                    w.c0(false);
                }
                z98 z98Var = this.f;
                if (z98Var != null) {
                    z98Var.setTranslationX(0.0f);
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
