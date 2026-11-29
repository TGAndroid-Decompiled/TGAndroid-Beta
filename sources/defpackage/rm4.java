package defpackage;

import android.widget.ImageView;
public final class rm4 implements Runnable {
    public final byte a;
    public final an4 b;

    public rm4(an4 an4Var, byte b) {
        this.a = b;
        this.b = an4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        an4 an4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = an4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    an4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = an4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    an4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (an4Var.b() && an4Var.c()) {
                    float f = an4Var.S[0];
                    if (f >= an4Var.A * 0.5f) {
                        z = true;
                    }
                    if (an4Var.b.F(z, f, an4Var.J) && !an4Var.x) {
                        an4Var.x = true;
                        an4Var.q(true);
                        if (!an4Var.z) {
                            an4Var.z = true;
                            hm.d3(an4Var.V, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                hm.c3(new rm4(an4Var, (byte) 0));
                return;
            default:
                an4Var.getClass();
                hm.c3(new rm4(an4Var, (byte) 1));
                return;
        }
    }
}
