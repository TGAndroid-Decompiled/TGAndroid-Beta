package defpackage;
public final class ghb extends ihb {
    public final byte g;
    public final Object h;

    public ghb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                qv8 qv8Var = (qv8) obj;
                qv8Var.R = false;
                qv8Var.invalidate();
                return;
            case 1:
                nb8 x = ((gib) obj).x();
                if (x != null) {
                    x.e0(true);
                    return;
                }
                return;
            default:
                af0 af0Var = (af0) obj;
                af0Var.post(new ncb(af0Var, (byte) 10));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                qv8 qv8Var = (qv8) obj;
                qv8Var.R = true;
                qv8Var.invalidate();
                return;
            case 1:
                nb8 x = ((gib) obj).x();
                if (x != null) {
                    x.e0(false);
                }
                sa8 sa8Var = this.f;
                if (sa8Var != null) {
                    sa8Var.setTranslationX(0.0f);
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
