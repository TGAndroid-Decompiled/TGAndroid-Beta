package defpackage;

import android.widget.ImageView;
public final class go4 implements Runnable {
    public final byte a;
    public final qo4 b;

    public go4(qo4 qo4Var, byte b) {
        this.a = b;
        this.b = qo4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        qo4 qo4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = qo4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    qo4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = qo4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    qo4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (qo4Var.b() && qo4Var.c()) {
                    float f = qo4Var.S[0];
                    if (f >= qo4Var.A * 0.5f) {
                        z = true;
                    }
                    if (qo4Var.b.C(z, f, qo4Var.J) && !qo4Var.x) {
                        qo4Var.x = true;
                        qo4Var.q(true);
                        if (!qo4Var.z) {
                            qo4Var.z = true;
                            ol.e3(qo4Var.V, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ol.d3(new go4(qo4Var, (byte) 0));
                return;
            default:
                qo4Var.getClass();
                ol.d3(new go4(qo4Var, (byte) 1));
                return;
        }
    }
}
