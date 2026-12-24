package defpackage;

import android.widget.ImageView;
public final class ju4 implements Runnable {
    public final byte a;
    public final su4 b;

    public ju4(su4 su4Var, byte b) {
        this.a = b;
        this.b = su4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        su4 su4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = su4Var.o;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    su4Var.o.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = su4Var.o;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    su4Var.o.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (su4Var.b() && su4Var.c()) {
                    float f = su4Var.T[0];
                    if (f >= su4Var.B * 0.5f) {
                        z = true;
                    }
                    if (su4Var.b.z(z, f, su4Var.K) && !su4Var.y) {
                        su4Var.y = true;
                        su4Var.q(true);
                        if (!su4Var.A) {
                            su4Var.A = true;
                            cn.h3(su4Var.W, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                cn.g3(new ju4(su4Var, (byte) 0));
                return;
            default:
                su4Var.getClass();
                cn.g3(new ju4(su4Var, (byte) 1));
                return;
        }
    }
}
