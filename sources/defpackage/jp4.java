package defpackage;

import android.widget.ImageView;
public final class jp4 implements Runnable {
    public final byte a;
    public final tp4 b;

    public jp4(tp4 tp4Var, byte b) {
        this.a = b;
        this.b = tp4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        tp4 tp4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = tp4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    tp4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = tp4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    tp4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (tp4Var.b() && tp4Var.c()) {
                    float f = tp4Var.S[0];
                    if (f >= tp4Var.A * 0.5f) {
                        z = true;
                    }
                    if (tp4Var.b.E(z, f, tp4Var.J) && !tp4Var.x) {
                        tp4Var.x = true;
                        tp4Var.q(true);
                        if (!tp4Var.z) {
                            tp4Var.z = true;
                            bm.h3(tp4Var.V, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                bm.g3(new jp4(tp4Var, (byte) 0));
                return;
            default:
                tp4Var.getClass();
                bm.g3(new jp4(tp4Var, (byte) 1));
                return;
        }
    }
}
