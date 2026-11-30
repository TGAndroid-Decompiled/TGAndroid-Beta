package defpackage;

import android.view.View;
public final class ji3 extends qn {
    public final byte b;
    public final dk3 c;

    public ji3(dk3 dk3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = dk3Var;
                super("viewPagerTranslation", (byte) 0);
                return;
            default:
                this.c = dk3Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((dk3) obj).V4(f);
                return;
            default:
                dk3 dk3Var = this.c;
                dk3Var.J0 = f;
                ((View) obj).setTranslationY(dk3Var.K0 + f);
                dk3Var.a3();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        dk3 dk3Var = this.c;
        switch (b) {
            case 0:
                dk3 dk3Var2 = (dk3) obj;
                return Float.valueOf(dk3Var.O);
            default:
                View view = (View) obj;
                return Float.valueOf(dk3Var.J0);
        }
    }
}
