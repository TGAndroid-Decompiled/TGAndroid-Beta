package defpackage;

import android.view.View;
public final class jl3 extends ep {
    public final byte b;
    public final an3 c;

    public jl3(an3 an3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = an3Var;
                super("viewPagerTranslation", (byte) 0);
                return;
            default:
                this.c = an3Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((an3) obj).e5(f);
                return;
            default:
                an3 an3Var = this.c;
                an3Var.M0 = f;
                ((View) obj).setTranslationY(an3Var.N0 + f);
                an3Var.i3();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        an3 an3Var = this.c;
        switch (b) {
            case 0:
                an3 an3Var2 = (an3) obj;
                return Float.valueOf(an3Var.R);
            default:
                View view = (View) obj;
                return Float.valueOf(an3Var.M0);
        }
    }
}
