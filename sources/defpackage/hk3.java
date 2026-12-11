package defpackage;

import android.view.View;
public final class hk3 extends ro {
    public final byte b;
    public final am3 c;

    public hk3(am3 am3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = am3Var;
                super("viewPagerTranslation", (byte) 0);
                return;
            default:
                this.c = am3Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((am3) obj).X4(f);
                return;
            default:
                am3 am3Var = this.c;
                am3Var.J0 = f;
                ((View) obj).setTranslationY(am3Var.K0 + f);
                am3Var.b3();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        am3 am3Var = this.c;
        switch (b) {
            case 0:
                am3 am3Var2 = (am3) obj;
                return Float.valueOf(am3Var.O);
            default:
                View view = (View) obj;
                return Float.valueOf(am3Var.J0);
        }
    }
}
