package defpackage;
public final class ngb extends pgb {
    public final byte g;
    public final Object h;

    public ngb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                av8 av8Var = (av8) obj;
                av8Var.R = false;
                av8Var.invalidate();
                return;
            case 1:
                xa8 w = ((nhb) obj).w();
                if (w != null) {
                    w.c0(true);
                    return;
                }
                return;
            default:
                ne0 ne0Var = (ne0) obj;
                ne0Var.post(new ubb(ne0Var, (byte) 10));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                av8 av8Var = (av8) obj;
                av8Var.R = true;
                av8Var.invalidate();
                return;
            case 1:
                xa8 w = ((nhb) obj).w();
                if (w != null) {
                    w.c0(false);
                }
                ca8 ca8Var = this.f;
                if (ca8Var != null) {
                    ca8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                ((ne0) obj).setVisibility(0);
                return;
        }
    }
}
