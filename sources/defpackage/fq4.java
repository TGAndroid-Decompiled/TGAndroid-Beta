package defpackage;

import android.widget.ImageView;
public final class fq4 implements Runnable {
    public final byte a;
    public final pq4 b;

    public fq4(pq4 pq4Var, byte b) {
        this.a = b;
        this.b = pq4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        pq4 pq4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = pq4Var.o;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    pq4Var.o.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = pq4Var.o;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    pq4Var.o.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (pq4Var.b() && pq4Var.c()) {
                    float f = pq4Var.T[0];
                    if (f >= pq4Var.B * 0.5f) {
                        z = true;
                    }
                    if (pq4Var.b.x(z, f, pq4Var.K) && !pq4Var.y) {
                        pq4Var.y = true;
                        pq4Var.q(true);
                        if (!pq4Var.A) {
                            pq4Var.A = true;
                            nm.i3(pq4Var.W, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                nm.h3(new fq4(pq4Var, (byte) 0));
                return;
            default:
                pq4Var.getClass();
                nm.h3(new fq4(pq4Var, (byte) 1));
                return;
        }
    }
}
