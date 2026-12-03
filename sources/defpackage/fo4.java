package defpackage;

import android.widget.ImageView;
public final class fo4 implements Runnable {
    public final byte a;
    public final po4 b;

    public fo4(po4 po4Var, byte b) {
        this.a = b;
        this.b = po4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        po4 po4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = po4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    po4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = po4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    po4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (po4Var.b() && po4Var.c()) {
                    float f = po4Var.S[0];
                    if (f >= po4Var.A * 0.5f) {
                        z = true;
                    }
                    if (po4Var.b.C(z, f, po4Var.J) && !po4Var.x) {
                        po4Var.x = true;
                        po4Var.q(true);
                        if (!po4Var.z) {
                            po4Var.z = true;
                            ol.e3(po4Var.V, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ol.d3(new fo4(po4Var, (byte) 0));
                return;
            default:
                po4Var.getClass();
                ol.d3(new fo4(po4Var, (byte) 1));
                return;
        }
    }
}
