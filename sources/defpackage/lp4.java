package defpackage;

import android.widget.ImageView;
public final class lp4 implements Runnable {
    public final byte a;
    public final up4 b;

    public lp4(up4 up4Var, byte b) {
        this.a = b;
        this.b = up4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        up4 up4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = up4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    up4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = up4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    up4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (up4Var.b() && up4Var.c()) {
                    float f = up4Var.S[0];
                    if (f >= up4Var.A * 0.5f) {
                        z = true;
                    }
                    if (up4Var.b.T(z, f, up4Var.J) && !up4Var.x) {
                        up4Var.x = true;
                        up4Var.q(true);
                        if (!up4Var.z) {
                            up4Var.z = true;
                            bm.g3(up4Var.V, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                bm.f3(new lp4(up4Var, (byte) 0));
                return;
            default:
                up4Var.getClass();
                bm.f3(new lp4(up4Var, (byte) 1));
                return;
        }
    }
}
