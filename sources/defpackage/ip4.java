package defpackage;

import android.widget.ImageView;
public final class ip4 implements Runnable {
    public final byte a;
    public final rp4 b;

    public ip4(rp4 rp4Var, byte b) {
        this.a = b;
        this.b = rp4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        rp4 rp4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = rp4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    rp4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = rp4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    rp4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (rp4Var.b() && rp4Var.c()) {
                    float f = rp4Var.S[0];
                    if (f >= rp4Var.A * 0.5f) {
                        z = true;
                    }
                    if (rp4Var.b.T(z, f, rp4Var.J) && !rp4Var.x) {
                        rp4Var.x = true;
                        rp4Var.q(true);
                        if (!rp4Var.z) {
                            rp4Var.z = true;
                            bm.g3(rp4Var.V, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                bm.f3(new ip4(rp4Var, (byte) 0));
                return;
            default:
                rp4Var.getClass();
                bm.f3(new ip4(rp4Var, (byte) 1));
                return;
        }
    }
}
