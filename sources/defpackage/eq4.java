package defpackage;

import android.widget.ImageView;
public final class eq4 implements Runnable {
    public final byte a;
    public final oq4 b;

    public eq4(oq4 oq4Var, byte b) {
        this.a = b;
        this.b = oq4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        oq4 oq4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = oq4Var.o;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    oq4Var.o.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = oq4Var.o;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    oq4Var.o.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (oq4Var.b() && oq4Var.c()) {
                    float f = oq4Var.T[0];
                    if (f >= oq4Var.B * 0.5f) {
                        z = true;
                    }
                    if (oq4Var.b.x(z, f, oq4Var.K) && !oq4Var.y) {
                        oq4Var.y = true;
                        oq4Var.q(true);
                        if (!oq4Var.A) {
                            oq4Var.A = true;
                            nm.i3(oq4Var.W, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                nm.h3(new eq4(oq4Var, (byte) 0));
                return;
            default:
                oq4Var.getClass();
                nm.h3(new eq4(oq4Var, (byte) 1));
                return;
        }
    }
}
