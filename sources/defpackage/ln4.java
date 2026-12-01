package defpackage;

import android.widget.ImageView;
public final class ln4 implements Runnable {
    public final byte a;
    public final wn4 b;

    public ln4(wn4 wn4Var, byte b) {
        this.a = b;
        this.b = wn4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        wn4 wn4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = wn4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    wn4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = wn4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    wn4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (wn4Var.b() && wn4Var.c()) {
                    float f = wn4Var.S[0];
                    if (f >= wn4Var.A * 0.5f) {
                        z = true;
                    }
                    if (wn4Var.b.C(z, f, wn4Var.J) && !wn4Var.x) {
                        wn4Var.x = true;
                        wn4Var.q(true);
                        if (!wn4Var.z) {
                            wn4Var.z = true;
                            gl.e3(wn4Var.V, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                gl.d3(new ln4(wn4Var, (byte) 0));
                return;
            default:
                wn4Var.getClass();
                gl.d3(new ln4(wn4Var, (byte) 1));
                return;
        }
    }
}
