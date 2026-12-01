package defpackage;

import android.widget.ImageView;
public final class mn4 implements Runnable {
    public final byte a;
    public final xn4 b;

    public mn4(xn4 xn4Var, byte b) {
        this.a = b;
        this.b = xn4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        xn4 xn4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = xn4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    xn4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = xn4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    xn4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (xn4Var.b() && xn4Var.c()) {
                    float f = xn4Var.S[0];
                    if (f >= xn4Var.A * 0.5f) {
                        z = true;
                    }
                    if (xn4Var.b.C(z, f, xn4Var.J) && !xn4Var.x) {
                        xn4Var.x = true;
                        xn4Var.q(true);
                        if (!xn4Var.z) {
                            xn4Var.z = true;
                            gl.e3(xn4Var.V, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                gl.d3(new mn4(xn4Var, (byte) 0));
                return;
            default:
                xn4Var.getClass();
                gl.d3(new mn4(xn4Var, (byte) 1));
                return;
        }
    }
}
