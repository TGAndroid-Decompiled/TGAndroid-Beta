package defpackage;
public final class qlb extends slb {
    public final byte g;
    public final Object h;

    public qlb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                iz8 iz8Var = (iz8) obj;
                iz8Var.R = false;
                iz8Var.invalidate();
                return;
            case 1:
                ff8 w = ((qmb) obj).w();
                if (w != null) {
                    w.W(true);
                    return;
                }
                return;
            default:
                mf0 mf0Var = (mf0) obj;
                mf0Var.post(new y8b(mf0Var, (byte) 23));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                iz8 iz8Var = (iz8) obj;
                iz8Var.R = true;
                iz8Var.invalidate();
                return;
            case 1:
                ff8 w = ((qmb) obj).w();
                if (w != null) {
                    w.W(false);
                }
                le8 le8Var = this.f;
                if (le8Var != null) {
                    le8Var.setTranslationX(0.0f);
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
