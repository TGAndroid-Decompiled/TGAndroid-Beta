package defpackage;

import android.view.View;
public final class p87 implements View.OnClickListener {
    public final byte a;
    public final z87 b;

    public p87(z87 z87Var, byte b) {
        this.a = b;
        this.b = z87Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        z87 z87Var = this.b;
        switch (b) {
            case 0:
                z87Var.dismiss();
                return;
            default:
                if (z87Var.r.g()) {
                    z87Var.f.getClass();
                    n97.j(2);
                }
                z87Var.dismiss();
                return;
        }
    }
}
