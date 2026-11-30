package defpackage;
public final class jfb extends lfb {
    public final byte g;
    public final Object h;

    public jfb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                wt8 wt8Var = (wt8) obj;
                wt8Var.R = false;
                wt8Var.invalidate();
                return;
            case 1:
                t98 w = ((jgb) obj).w();
                if (w != null) {
                    w.c0(true);
                    return;
                }
                return;
            default:
                de0 de0Var = (de0) obj;
                de0Var.post(new qbb(de0Var, (byte) 8));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                wt8 wt8Var = (wt8) obj;
                wt8Var.R = true;
                wt8Var.invalidate();
                return;
            case 1:
                t98 w = ((jgb) obj).w();
                if (w != null) {
                    w.c0(false);
                }
                z88 z88Var = this.f;
                if (z88Var != null) {
                    z88Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                ((de0) obj).setVisibility(0);
                return;
        }
    }
}
