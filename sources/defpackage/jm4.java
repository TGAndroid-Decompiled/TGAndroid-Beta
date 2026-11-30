package defpackage;

import android.widget.ImageView;
public final class jm4 implements Runnable {
    public final byte a;
    public final um4 b;

    public jm4(um4 um4Var, byte b) {
        this.a = b;
        this.b = um4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        um4 um4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = um4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    um4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = um4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    um4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (um4Var.b() && um4Var.c()) {
                    float f = um4Var.S[0];
                    if (f >= um4Var.A * 0.5f) {
                        z = true;
                    }
                    if (um4Var.b.G(z, f, um4Var.J) && !um4Var.x) {
                        um4Var.x = true;
                        um4Var.q(true);
                        if (!um4Var.z) {
                            um4Var.z = true;
                            gl.e3(um4Var.V, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                gl.d3(new jm4(um4Var, (byte) 0));
                return;
            default:
                um4Var.getClass();
                gl.d3(new jm4(um4Var, (byte) 1));
                return;
        }
    }
}
