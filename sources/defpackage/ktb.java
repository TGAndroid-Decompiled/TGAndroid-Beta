package defpackage;
public final class ktb extends mtb {
    public final byte g;
    public final Object h;

    public ktb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                d69 d69Var = (d69) obj;
                d69Var.U = false;
                d69Var.invalidate();
                return;
            case 1:
                xl8 x = ((kub) obj).x();
                if (x != null) {
                    x.W(true);
                    return;
                }
                return;
            default:
                xf0 xf0Var = (xf0) obj;
                xf0Var.post(new ibb(xf0Var, (byte) 29));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                d69 d69Var = (d69) obj;
                d69Var.U = true;
                d69Var.invalidate();
                return;
            case 1:
                xl8 x = ((kub) obj).x();
                if (x != null) {
                    x.W(false);
                }
                el8 el8Var = this.f;
                if (el8Var != null) {
                    el8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                ((xf0) obj).setVisibility(0);
                return;
        }
    }
}
