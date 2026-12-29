package defpackage;
public final class llb extends nlb {
    public final byte g;
    public final Object h;

    public llb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                p09 p09Var = (p09) obj;
                p09Var.U = false;
                p09Var.invalidate();
                return;
            case 1:
                tg8 x = ((lmb) obj).x();
                if (x != null) {
                    x.W(true);
                    return;
                }
                return;
            default:
                cg0 cg0Var = (cg0) obj;
                cg0Var.post(new vib(cg0Var, (byte) 7));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                p09 p09Var = (p09) obj;
                p09Var.U = true;
                p09Var.invalidate();
                return;
            case 1:
                tg8 x = ((lmb) obj).x();
                if (x != null) {
                    x.W(false);
                }
                ag8 ag8Var = this.f;
                if (ag8Var != null) {
                    ag8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                ((cg0) obj).setVisibility(0);
                return;
        }
    }
}
