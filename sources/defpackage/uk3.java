package defpackage;

import android.view.View;
public final class uk3 extends so {
    public final byte b;
    public final om3 c;

    public uk3(om3 om3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = om3Var;
                super("viewPagerTranslation", (byte) 0);
                return;
            default:
                this.c = om3Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((om3) obj).X4(f);
                return;
            default:
                om3 om3Var = this.c;
                om3Var.J0 = f;
                ((View) obj).setTranslationY(om3Var.K0 + f);
                om3Var.b3();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        om3 om3Var = this.c;
        switch (b) {
            case 0:
                om3 om3Var2 = (om3) obj;
                return Float.valueOf(om3Var.O);
            default:
                View view = (View) obj;
                return Float.valueOf(om3Var.J0);
        }
    }
}
