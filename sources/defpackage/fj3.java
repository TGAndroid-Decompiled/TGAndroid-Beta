package defpackage;

import android.view.View;
public final class fj3 extends qn {
    public final byte b;
    public final yk3 c;

    public fj3(yk3 yk3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = yk3Var;
                super("viewPagerTranslation", (byte) 0);
                return;
            default:
                this.c = yk3Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((yk3) obj).W4(f);
                return;
            default:
                yk3 yk3Var = this.c;
                yk3Var.J0 = f;
                ((View) obj).setTranslationY(yk3Var.K0 + f);
                yk3Var.b3();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        yk3 yk3Var = this.c;
        switch (b) {
            case 0:
                yk3 yk3Var2 = (yk3) obj;
                return Float.valueOf(yk3Var.O);
            default:
                View view = (View) obj;
                return Float.valueOf(yk3Var.J0);
        }
    }
}
