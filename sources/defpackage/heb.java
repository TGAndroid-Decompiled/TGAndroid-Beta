package defpackage;
public final class heb extends jeb {
    public final byte g;
    public final Object h;

    public heb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                ov8 ov8Var = (ov8) obj;
                ov8Var.U = false;
                ov8Var.invalidate();
                return;
            case 1:
                xb8 x = ((efb) obj).x();
                if (x != null) {
                    x.W(true);
                    return;
                }
                return;
            default:
                wf0 wf0Var = (wf0) obj;
                wf0Var.post(new ocb(wf0Var, (byte) 4));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                ov8 ov8Var = (ov8) obj;
                ov8Var.U = true;
                ov8Var.invalidate();
                return;
            case 1:
                xb8 x = ((efb) obj).x();
                if (x != null) {
                    x.W(false);
                }
                eb8 eb8Var = this.f;
                if (eb8Var != null) {
                    eb8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                ((wf0) obj).setVisibility(0);
                return;
        }
    }
}
