package defpackage;

import android.view.View;
public final class qy6 implements View.OnClickListener {
    public final byte a;
    public final az6 b;

    public qy6(az6 az6Var, byte b) {
        this.a = b;
        this.b = az6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        az6 az6Var = this.b;
        switch (b) {
            case 0:
                az6Var.dismiss();
                return;
            default:
                if (az6Var.r.g()) {
                    az6Var.f.getClass();
                    pz6.j(2);
                }
                az6Var.dismiss();
                return;
        }
    }
}
