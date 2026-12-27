package defpackage;

import android.view.View;
public final class go3 extends rp {
    public final byte b;
    public final zp3 c;

    public go3(zp3 zp3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = zp3Var;
                super("viewPagerTranslation", (byte) 0);
                return;
            default:
                this.c = zp3Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((zp3) obj).e5(f);
                return;
            default:
                zp3 zp3Var = this.c;
                zp3Var.M0 = f;
                ((View) obj).setTranslationY(zp3Var.N0 + f);
                zp3Var.i3();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        zp3 zp3Var = this.c;
        switch (b) {
            case 0:
                zp3 zp3Var2 = (zp3) obj;
                return Float.valueOf(zp3Var.R);
            default:
                View view = (View) obj;
                return Float.valueOf(zp3Var.M0);
        }
    }
}
