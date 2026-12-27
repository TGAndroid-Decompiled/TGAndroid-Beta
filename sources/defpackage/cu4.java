package defpackage;

import android.widget.ImageView;
public final class cu4 implements Runnable {
    public final byte a;
    public final mu4 b;

    public cu4(mu4 mu4Var, byte b) {
        this.a = b;
        this.b = mu4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        mu4 mu4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = mu4Var.o;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    mu4Var.o.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = mu4Var.o;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    mu4Var.o.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (mu4Var.b() && mu4Var.c()) {
                    float f = mu4Var.T[0];
                    if (f >= mu4Var.B * 0.5f) {
                        z = true;
                    }
                    if (mu4Var.b.z(z, f, mu4Var.K) && !mu4Var.y) {
                        mu4Var.y = true;
                        mu4Var.q(true);
                        if (!mu4Var.A) {
                            mu4Var.A = true;
                            an.i3(mu4Var.W, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                an.h3(new cu4(mu4Var, (byte) 0));
                return;
            default:
                mu4Var.getClass();
                an.h3(new cu4(mu4Var, (byte) 1));
                return;
        }
    }
}
