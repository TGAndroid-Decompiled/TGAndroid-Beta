package defpackage;
public final class qjb extends sjb {
    public final byte g;
    public final Object h;

    public qjb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                yy8 yy8Var = (yy8) obj;
                yy8Var.U = false;
                yy8Var.invalidate();
                return;
            case 1:
                bf8 x = ((qkb) obj).x();
                if (x != null) {
                    x.W(true);
                    return;
                }
                return;
            default:
                cg0 cg0Var = (cg0) obj;
                cg0Var.post(new ghb(cg0Var, (byte) 5));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                yy8 yy8Var = (yy8) obj;
                yy8Var.U = true;
                yy8Var.invalidate();
                return;
            case 1:
                bf8 x = ((qkb) obj).x();
                if (x != null) {
                    x.W(false);
                }
                ie8 ie8Var = this.f;
                if (ie8Var != null) {
                    ie8Var.setTranslationX(0.0f);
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
