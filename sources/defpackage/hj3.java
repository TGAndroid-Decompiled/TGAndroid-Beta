package defpackage;

import android.view.View;
public final class hj3 extends so {
    public final byte b;
    public final bl3 c;

    public hj3(bl3 bl3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = bl3Var;
                super("viewPagerTranslation", (byte) 0);
                return;
            default:
                this.c = bl3Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((bl3) obj).W4(f);
                return;
            default:
                bl3 bl3Var = this.c;
                bl3Var.J0 = f;
                ((View) obj).setTranslationY(bl3Var.K0 + f);
                bl3Var.b3();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        bl3 bl3Var = this.c;
        switch (b) {
            case 0:
                bl3 bl3Var2 = (bl3) obj;
                return Float.valueOf(bl3Var.O);
            default:
                View view = (View) obj;
                return Float.valueOf(bl3Var.J0);
        }
    }
}
