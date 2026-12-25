package defpackage;

import android.widget.ImageView;
public final class hu4 implements Runnable {
    public final byte a;
    public final qu4 b;

    public hu4(qu4 qu4Var, byte b) {
        this.a = b;
        this.b = qu4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        qu4 qu4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = qu4Var.o;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    qu4Var.o.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = qu4Var.o;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    qu4Var.o.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (qu4Var.b() && qu4Var.c()) {
                    float f = qu4Var.T[0];
                    if (f >= qu4Var.B * 0.5f) {
                        z = true;
                    }
                    if (qu4Var.b.z(z, f, qu4Var.K) && !qu4Var.y) {
                        qu4Var.y = true;
                        qu4Var.q(true);
                        if (!qu4Var.A) {
                            qu4Var.A = true;
                            cn.h3(qu4Var.W, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                cn.g3(new hu4(qu4Var, (byte) 0));
                return;
            default:
                qu4Var.getClass();
                cn.g3(new hu4(qu4Var, (byte) 1));
                return;
        }
    }
}
