package defpackage;
public final class hhb extends jhb {
    public final byte g;
    public final Object h;

    public hhb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                rv8 rv8Var = (rv8) obj;
                rv8Var.R = false;
                rv8Var.invalidate();
                return;
            case 1:
                ob8 x = ((hib) obj).x();
                if (x != null) {
                    x.e0(true);
                    return;
                }
                return;
            default:
                af0 af0Var = (af0) obj;
                af0Var.post(new ocb(af0Var, (byte) 10));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                rv8 rv8Var = (rv8) obj;
                rv8Var.R = true;
                rv8Var.invalidate();
                return;
            case 1:
                ob8 x = ((hib) obj).x();
                if (x != null) {
                    x.e0(false);
                }
                ta8 ta8Var = this.f;
                if (ta8Var != null) {
                    ta8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                ((af0) obj).setVisibility(0);
                return;
        }
    }
}
