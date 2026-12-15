package defpackage;
public final class glb extends ilb {
    public final byte g;
    public final Object h;

    public glb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                dz8 dz8Var = (dz8) obj;
                dz8Var.R = false;
                dz8Var.invalidate();
                return;
            case 1:
                bf8 w = ((gmb) obj).w();
                if (w != null) {
                    w.W(true);
                    return;
                }
                return;
            default:
                mf0 mf0Var = (mf0) obj;
                mf0Var.post(new u8b(mf0Var, (byte) 23));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                dz8 dz8Var = (dz8) obj;
                dz8Var.R = true;
                dz8Var.invalidate();
                return;
            case 1:
                bf8 w = ((gmb) obj).w();
                if (w != null) {
                    w.W(false);
                }
                he8 he8Var = this.f;
                if (he8Var != null) {
                    he8Var.setTranslationX(0.0f);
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
