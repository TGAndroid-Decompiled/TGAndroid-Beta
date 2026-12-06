package defpackage;

import android.widget.ImageView;
public final class qo4 implements Runnable {
    public final byte a;
    public final ap4 b;

    public qo4(ap4 ap4Var, byte b) {
        this.a = b;
        this.b = ap4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        ap4 ap4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = ap4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    ap4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = ap4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    ap4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (ap4Var.b() && ap4Var.c()) {
                    float f = ap4Var.S[0];
                    if (f >= ap4Var.A * 0.5f) {
                        z = true;
                    }
                    if (ap4Var.b.J(z, f, ap4Var.J) && !ap4Var.x) {
                        ap4Var.x = true;
                        ap4Var.q(true);
                        if (!ap4Var.z) {
                            ap4Var.z = true;
                            ul.f3(ap4Var.V, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ul.e3(new qo4(ap4Var, (byte) 0));
                return;
            default:
                ap4Var.getClass();
                ul.e3(new qo4(ap4Var, (byte) 1));
                return;
        }
    }
}
