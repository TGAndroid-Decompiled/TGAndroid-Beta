package defpackage;

import android.view.View;
public final class mi3 extends rn {
    public final byte b;
    public final gk3 c;

    public mi3(gk3 gk3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = gk3Var;
                super("viewPagerTranslation", (byte) 0);
                return;
            default:
                this.c = gk3Var;
                return;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((gk3) obj).V4(f);
                return;
            default:
                gk3 gk3Var = this.c;
                gk3Var.J0 = f;
                ((View) obj).setTranslationY(gk3Var.K0 + f);
                gk3Var.a3();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        gk3 gk3Var = this.c;
        switch (b) {
            case 0:
                gk3 gk3Var2 = (gk3) obj;
                return Float.valueOf(gk3Var.O);
            default:
                View view = (View) obj;
                return Float.valueOf(gk3Var.J0);
        }
    }
}
