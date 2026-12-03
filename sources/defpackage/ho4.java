package defpackage;

import android.widget.ImageView;
public final class ho4 implements Runnable {
    public final byte a;
    public final ro4 b;

    public ho4(ro4 ro4Var, byte b) {
        this.a = b;
        this.b = ro4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        ro4 ro4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = ro4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    ro4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = ro4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    ro4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (ro4Var.b() && ro4Var.c()) {
                    float f = ro4Var.S[0];
                    if (f >= ro4Var.A * 0.5f) {
                        z = true;
                    }
                    if (ro4Var.b.C(z, f, ro4Var.J) && !ro4Var.x) {
                        ro4Var.x = true;
                        ro4Var.q(true);
                        if (!ro4Var.z) {
                            ro4Var.z = true;
                            pl.f3(ro4Var.V, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                pl.e3(new ho4(ro4Var, (byte) 0));
                return;
            default:
                ro4Var.getClass();
                pl.e3(new ho4(ro4Var, (byte) 1));
                return;
        }
    }
}
