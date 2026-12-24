package defpackage;
public final class rnb extends tnb {
    public final byte g;
    public final Object h;

    public rnb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                z09 z09Var = (z09) obj;
                z09Var.R = false;
                z09Var.invalidate();
                return;
            case 1:
                vg8 x = ((qob) obj).x();
                if (x != null) {
                    x.W(true);
                    return;
                }
                return;
            default:
                mf0 mf0Var = (mf0) obj;
                mf0Var.post(new mcb(mf0Var, (byte) 21));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                z09 z09Var = (z09) obj;
                z09Var.R = true;
                z09Var.invalidate();
                return;
            case 1:
                vg8 x = ((qob) obj).x();
                if (x != null) {
                    x.W(false);
                }
                cg8 cg8Var = this.f;
                if (cg8Var != null) {
                    cg8Var.setTranslationX(0.0f);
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
