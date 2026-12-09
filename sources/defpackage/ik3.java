package defpackage;

import android.view.View;
public final class ik3 extends ro {
    public final byte b;
    public final bm3 c;

    public ik3(bm3 bm3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = bm3Var;
                super("viewPagerTranslation", (byte) 0);
                return;
            default:
                this.c = bm3Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((bm3) obj).W4(f);
                return;
            default:
                bm3 bm3Var = this.c;
                bm3Var.J0 = f;
                ((View) obj).setTranslationY(bm3Var.K0 + f);
                bm3Var.a3();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        bm3 bm3Var = this.c;
        switch (b) {
            case 0:
                bm3 bm3Var2 = (bm3) obj;
                return Float.valueOf(bm3Var.O);
            default:
                View view = (View) obj;
                return Float.valueOf(bm3Var.J0);
        }
    }
}
