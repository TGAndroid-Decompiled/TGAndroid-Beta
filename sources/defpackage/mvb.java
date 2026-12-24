package defpackage;
public final class mvb extends ovb {
    public final byte g;
    public final Object h;

    public mvb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                q79 q79Var = (q79) obj;
                q79Var.U = false;
                q79Var.invalidate();
                return;
            case 1:
                jn8 w = ((lwb) obj).w();
                if (w != null) {
                    w.W(true);
                    return;
                }
                return;
            default:
                yg0 yg0Var = (yg0) obj;
                yg0Var.post(new vub(yg0Var, (byte) 2));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                q79 q79Var = (q79) obj;
                q79Var.U = true;
                q79Var.invalidate();
                return;
            case 1:
                jn8 w = ((lwb) obj).w();
                if (w != null) {
                    w.W(false);
                }
                qm8 qm8Var = this.f;
                if (qm8Var != null) {
                    qm8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                ((yg0) obj).setVisibility(0);
                return;
        }
    }
}
