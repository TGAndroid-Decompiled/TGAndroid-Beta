package defpackage;

import android.view.View;
public final class il3 extends ep {
    public final byte b;
    public final zm3 c;

    public il3(zm3 zm3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = zm3Var;
                super("viewPagerTranslation", (byte) 0);
                return;
            default:
                this.c = zm3Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((zm3) obj).e5(f);
                return;
            default:
                zm3 zm3Var = this.c;
                zm3Var.M0 = f;
                ((View) obj).setTranslationY(zm3Var.N0 + f);
                zm3Var.i3();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        zm3 zm3Var = this.c;
        switch (b) {
            case 0:
                zm3 zm3Var2 = (zm3) obj;
                return Float.valueOf(zm3Var.R);
            default:
                View view = (View) obj;
                return Float.valueOf(zm3Var.M0);
        }
    }
}
