package defpackage;

import android.view.View;
public final class ek3 extends ko {
    public final byte b;
    public final xl3 c;

    public ek3(xl3 xl3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = xl3Var;
                super("viewPagerTranslation", (byte) 0);
                return;
            default:
                this.c = xl3Var;
                return;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((xl3) obj).W4(f);
                return;
            default:
                xl3 xl3Var = this.c;
                xl3Var.J0 = f;
                ((View) obj).setTranslationY(xl3Var.K0 + f);
                xl3Var.a3();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        xl3 xl3Var = this.c;
        switch (b) {
            case 0:
                xl3 xl3Var2 = (xl3) obj;
                return Float.valueOf(xl3Var.O);
            default:
                View view = (View) obj;
                return Float.valueOf(xl3Var.J0);
        }
    }
}
