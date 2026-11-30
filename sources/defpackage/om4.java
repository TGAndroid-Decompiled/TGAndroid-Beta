package defpackage;

import android.widget.ImageView;
public final class om4 implements Runnable {
    public final byte a;
    public final zm4 b;

    public om4(zm4 zm4Var, byte b) {
        this.a = b;
        this.b = zm4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        zm4 zm4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = zm4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    zm4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = zm4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    zm4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (zm4Var.b() && zm4Var.c()) {
                    float f = zm4Var.S[0];
                    if (f >= zm4Var.A * 0.5f) {
                        z = true;
                    }
                    if (zm4Var.b.F(z, f, zm4Var.J) && !zm4Var.x) {
                        zm4Var.x = true;
                        zm4Var.q(true);
                        if (!zm4Var.z) {
                            zm4Var.z = true;
                            hl.e3(zm4Var.V, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                hl.d3(new om4(zm4Var, (byte) 0));
                return;
            default:
                zm4Var.getClass();
                hl.d3(new om4(zm4Var, (byte) 1));
                return;
        }
    }
}
