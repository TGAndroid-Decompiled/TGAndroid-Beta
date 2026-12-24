package defpackage;

import android.view.View;
public final class no3 extends tp {
    public final byte b;
    public final gq3 c;

    public no3(gq3 gq3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = gq3Var;
                super("viewPagerTranslation", (byte) 0);
                return;
            default:
                this.c = gq3Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((gq3) obj).e5(f);
                return;
            default:
                gq3 gq3Var = this.c;
                gq3Var.M0 = f;
                ((View) obj).setTranslationY(gq3Var.N0 + f);
                gq3Var.i3();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        gq3 gq3Var = this.c;
        switch (b) {
            case 0:
                gq3 gq3Var2 = (gq3) obj;
                return Float.valueOf(gq3Var.R);
            default:
                View view = (View) obj;
                return Float.valueOf(gq3Var.M0);
        }
    }
}
