package defpackage;

import android.view.View;
public final class lo3 extends tp {
    public final byte b;
    public final eq3 c;

    public lo3(eq3 eq3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = eq3Var;
                super("viewPagerTranslation", (byte) 0);
                return;
            default:
                this.c = eq3Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((eq3) obj).e5(f);
                return;
            default:
                eq3 eq3Var = this.c;
                eq3Var.M0 = f;
                ((View) obj).setTranslationY(eq3Var.N0 + f);
                eq3Var.i3();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        eq3 eq3Var = this.c;
        switch (b) {
            case 0:
                eq3 eq3Var2 = (eq3) obj;
                return Float.valueOf(eq3Var.R);
            default:
                View view = (View) obj;
                return Float.valueOf(eq3Var.M0);
        }
    }
}
