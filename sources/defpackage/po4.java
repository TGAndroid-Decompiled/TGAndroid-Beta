package defpackage;

import android.widget.ImageView;
public final class po4 implements Runnable {
    public final byte a;
    public final zo4 b;

    public po4(zo4 zo4Var, byte b) {
        this.a = b;
        this.b = zo4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        zo4 zo4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = zo4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    zo4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = zo4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    zo4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (zo4Var.b() && zo4Var.c()) {
                    float f = zo4Var.S[0];
                    if (f >= zo4Var.A * 0.5f) {
                        z = true;
                    }
                    if (zo4Var.b.A(z, f, zo4Var.J) && !zo4Var.x) {
                        zo4Var.x = true;
                        zo4Var.q(true);
                        if (!zo4Var.z) {
                            zo4Var.z = true;
                            pl.f3(zo4Var.V, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                pl.e3(new po4(zo4Var, (byte) 0));
                return;
            default:
                zo4Var.getClass();
                pl.e3(new po4(zo4Var, (byte) 1));
                return;
        }
    }
}
