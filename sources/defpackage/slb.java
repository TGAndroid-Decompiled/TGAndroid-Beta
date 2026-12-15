package defpackage;
public final class slb extends ulb {
    public final byte g;
    public final Object h;

    public slb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                kz8 kz8Var = (kz8) obj;
                kz8Var.R = false;
                kz8Var.invalidate();
                return;
            case 1:
                hf8 w = ((smb) obj).w();
                if (w != null) {
                    w.W(true);
                    return;
                }
                return;
            default:
                mf0 mf0Var = (mf0) obj;
                mf0Var.post(new g8b(mf0Var, (byte) 24));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                kz8 kz8Var = (kz8) obj;
                kz8Var.R = true;
                kz8Var.invalidate();
                return;
            case 1:
                hf8 w = ((smb) obj).w();
                if (w != null) {
                    w.W(false);
                }
                ne8 ne8Var = this.f;
                if (ne8Var != null) {
                    ne8Var.setTranslationX(0.0f);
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
