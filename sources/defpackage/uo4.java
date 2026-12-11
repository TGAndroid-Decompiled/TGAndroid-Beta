package defpackage;

import android.widget.ImageView;
public final class uo4 implements Runnable {
    public final byte a;
    public final ep4 b;

    public uo4(ep4 ep4Var, byte b) {
        this.a = b;
        this.b = ep4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        ep4 ep4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = ep4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    ep4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = ep4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    ep4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (ep4Var.b() && ep4Var.c()) {
                    float f = ep4Var.S[0];
                    if (f >= ep4Var.A * 0.5f) {
                        z = true;
                    }
                    if (ep4Var.b.H(z, f, ep4Var.J) && !ep4Var.x) {
                        ep4Var.x = true;
                        ep4Var.q(true);
                        if (!ep4Var.z) {
                            ep4Var.z = true;
                            am.g3(ep4Var.V, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                am.f3(new uo4(ep4Var, (byte) 0));
                return;
            default:
                ep4Var.getClass();
                am.f3(new uo4(ep4Var, (byte) 1));
                return;
        }
    }
}
