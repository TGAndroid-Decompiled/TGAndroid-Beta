package defpackage;
public final class uib extends wib {
    public final byte g;
    public final Object h;

    public uib(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                yw8 yw8Var = (yw8) obj;
                yw8Var.R = false;
                yw8Var.invalidate();
                return;
            case 1:
                wc8 x = ((ujb) obj).x();
                if (x != null) {
                    x.e0(true);
                    return;
                }
                return;
            default:
                bf0 bf0Var = (bf0) obj;
                bf0Var.post(new icb(bf0Var, (byte) 16));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                yw8 yw8Var = (yw8) obj;
                yw8Var.R = true;
                yw8Var.invalidate();
                return;
            case 1:
                wc8 x = ((ujb) obj).x();
                if (x != null) {
                    x.e0(false);
                }
                dc8 dc8Var = this.f;
                if (dc8Var != null) {
                    dc8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                ((bf0) obj).setVisibility(0);
                return;
        }
    }
}
