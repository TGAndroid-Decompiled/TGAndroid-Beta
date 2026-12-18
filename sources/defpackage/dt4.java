package defpackage;

import android.widget.ImageView;
public final class dt4 implements Runnable {
    public final byte a;
    public final nt4 b;

    public dt4(nt4 nt4Var, byte b) {
        this.a = b;
        this.b = nt4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        nt4 nt4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = nt4Var.o;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    nt4Var.o.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = nt4Var.o;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    nt4Var.o.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (nt4Var.b() && nt4Var.c()) {
                    float f = nt4Var.T[0];
                    if (f >= nt4Var.B * 0.5f) {
                        z = true;
                    }
                    if (nt4Var.b.y(z, f, nt4Var.K) && !nt4Var.y) {
                        nt4Var.y = true;
                        nt4Var.q(true);
                        if (!nt4Var.A) {
                            nt4Var.A = true;
                            cm.g3(nt4Var.W, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                cm.f3(new dt4(nt4Var, (byte) 0));
                return;
            default:
                nt4Var.getClass();
                cm.f3(new dt4(nt4Var, (byte) 1));
                return;
        }
    }
}
