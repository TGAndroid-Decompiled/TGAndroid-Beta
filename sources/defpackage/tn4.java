package defpackage;

import android.widget.ImageView;
public final class tn4 implements Runnable {
    public final byte a;
    public final do4 b;

    public tn4(do4 do4Var, byte b) {
        this.a = b;
        this.b = do4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        do4 do4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = do4Var.o;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    do4Var.o.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = do4Var.o;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    do4Var.o.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (do4Var.b() && do4Var.c()) {
                    float f = do4Var.T[0];
                    if (f >= do4Var.B * 0.5f) {
                        z = true;
                    }
                    if (do4Var.b.B(z, f, do4Var.K) && !do4Var.y) {
                        do4Var.y = true;
                        do4Var.q(true);
                        if (!do4Var.A) {
                            do4Var.A = true;
                            pm.i3(do4Var.W, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                pm.h3(new tn4(do4Var, (byte) 0));
                return;
            default:
                do4Var.getClass();
                pm.h3(new tn4(do4Var, (byte) 1));
                return;
        }
    }
}
