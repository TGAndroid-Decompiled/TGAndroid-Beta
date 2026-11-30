package defpackage;
public final class ceb extends eeb {
    public final byte g;
    public final Object h;

    public ceb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                ns8 ns8Var = (ns8) obj;
                ns8Var.R = false;
                ns8Var.invalidate();
                return;
            case 1:
                m88 w = ((cfb) obj).w();
                if (w != null) {
                    w.c0(true);
                    return;
                }
                return;
            default:
                de0 de0Var = (de0) obj;
                de0Var.post(new ibb(de0Var, (byte) 7));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                ns8 ns8Var = (ns8) obj;
                ns8Var.R = true;
                ns8Var.invalidate();
                return;
            case 1:
                m88 w = ((cfb) obj).w();
                if (w != null) {
                    w.c0(false);
                }
                s78 s78Var = this.f;
                if (s78Var != null) {
                    s78Var.setTranslationX(0.0f);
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
