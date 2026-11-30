package defpackage;

import android.view.View;
public final class sx6 implements View.OnClickListener {
    public final byte a;
    public final cy6 b;

    public sx6(cy6 cy6Var, byte b) {
        this.a = b;
        this.b = cy6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cy6 cy6Var = this.b;
        switch (b) {
            case 0:
                cy6Var.dismiss();
                return;
            default:
                if (cy6Var.r.g()) {
                    cy6Var.f.getClass();
                    qy6.j(2);
                }
                cy6Var.dismiss();
                return;
        }
    }
}
