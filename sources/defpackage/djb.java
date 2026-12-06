package defpackage;
public final class djb extends fjb {
    public final byte g;
    public final Object h;

    public djb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                gx8 gx8Var = (gx8) obj;
                gx8Var.R = false;
                gx8Var.invalidate();
                return;
            case 1:
                dd8 w = ((dkb) obj).w();
                if (w != null) {
                    w.W(true);
                    return;
                }
                return;
            default:
                gf0 gf0Var = (gf0) obj;
                gf0Var.post(new rcb(gf0Var, (byte) 16));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                gx8 gx8Var = (gx8) obj;
                gx8Var.R = true;
                gx8Var.invalidate();
                return;
            case 1:
                dd8 w = ((dkb) obj).w();
                if (w != null) {
                    w.W(false);
                }
                kc8 kc8Var = this.f;
                if (kc8Var != null) {
                    kc8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                ((gf0) obj).setVisibility(0);
                return;
        }
    }
}
