package defpackage;
public final class nlb extends plb {
    public final byte g;
    public final Object h;

    public nlb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                hz8 hz8Var = (hz8) obj;
                hz8Var.R = false;
                hz8Var.invalidate();
                return;
            case 1:
                ef8 w = ((nmb) obj).w();
                if (w != null) {
                    w.W(true);
                    return;
                }
                return;
            default:
                mf0 mf0Var = (mf0) obj;
                mf0Var.post(new x8b(mf0Var, (byte) 23));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                hz8 hz8Var = (hz8) obj;
                hz8Var.R = true;
                hz8Var.invalidate();
                return;
            case 1:
                ef8 w = ((nmb) obj).w();
                if (w != null) {
                    w.W(false);
                }
                ke8 ke8Var = this.f;
                if (ke8Var != null) {
                    ke8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                ((mf0) obj).setVisibility(0);
                return;
        }
    }
}
