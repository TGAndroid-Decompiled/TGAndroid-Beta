package defpackage;
public final class ujb extends wjb {
    public final byte g;
    public final Object h;

    public ujb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                dy8 dy8Var = (dy8) obj;
                dy8Var.R = false;
                dy8Var.invalidate();
                return;
            case 1:
                zd8 w = ((ukb) obj).w();
                if (w != null) {
                    w.W(true);
                    return;
                }
                return;
            default:
                lf0 lf0Var = (lf0) obj;
                lf0Var.post(new lab(lf0Var, (byte) 20));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                dy8 dy8Var = (dy8) obj;
                dy8Var.R = true;
                dy8Var.invalidate();
                return;
            case 1:
                zd8 w = ((ukb) obj).w();
                if (w != null) {
                    w.W(false);
                }
                fd8 fd8Var = this.f;
                if (fd8Var != null) {
                    fd8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                ((lf0) obj).setVisibility(0);
                return;
        }
    }
}
