package defpackage;

import android.view.View;
public final class uk3 extends so {
    public final byte b;
    public final nm3 c;

    public uk3(nm3 nm3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = nm3Var;
                super("viewPagerTranslation", (byte) 0);
                return;
            default:
                this.c = nm3Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((nm3) obj).X4(f);
                return;
            default:
                nm3 nm3Var = this.c;
                nm3Var.J0 = f;
                ((View) obj).setTranslationY(nm3Var.K0 + f);
                nm3Var.b3();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        nm3 nm3Var = this.c;
        switch (b) {
            case 0:
                nm3 nm3Var2 = (nm3) obj;
                return Float.valueOf(nm3Var.O);
            default:
                View view = (View) obj;
                return Float.valueOf(nm3Var.J0);
        }
    }
}
