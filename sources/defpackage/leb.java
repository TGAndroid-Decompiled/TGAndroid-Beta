package defpackage;
public final class leb extends neb {
    public final byte g;
    public final Object h;

    public leb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                xs8 xs8Var = (xs8) obj;
                xs8Var.R = false;
                xs8Var.invalidate();
                return;
            case 1:
                x88 w = ((lfb) obj).w();
                if (w != null) {
                    w.c0(true);
                    return;
                }
                return;
            default:
                df0 df0Var = (df0) obj;
                df0Var.post(new bab(df0Var, (byte) 9));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                xs8 xs8Var = (xs8) obj;
                xs8Var.R = true;
                xs8Var.invalidate();
                return;
            case 1:
                x88 w = ((lfb) obj).w();
                if (w != null) {
                    w.c0(false);
                }
                c88 c88Var = this.f;
                if (c88Var != null) {
                    c88Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                ((df0) obj).setVisibility(0);
                return;
        }
    }
}
