package defpackage;

import android.view.View;
public final class in3 extends to {
    public final byte b;
    public final bp3 c;

    public in3(bp3 bp3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = bp3Var;
                super("viewPagerTranslation", (byte) 0);
                return;
            default:
                this.c = bp3Var;
                return;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((bp3) obj).e5(f);
                return;
            default:
                bp3 bp3Var = this.c;
                bp3Var.M0 = f;
                ((View) obj).setTranslationY(bp3Var.N0 + f);
                bp3Var.i3();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        bp3 bp3Var = this.c;
        switch (b) {
            case 0:
                bp3 bp3Var2 = (bp3) obj;
                return Float.valueOf(bp3Var.R);
            default:
                View view = (View) obj;
                return Float.valueOf(bp3Var.M0);
        }
    }
}
