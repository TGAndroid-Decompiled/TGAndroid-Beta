package defpackage;

import android.view.View;
public final class kx6 implements View.OnClickListener {
    public final byte a;
    public final ux6 b;

    public kx6(ux6 ux6Var, byte b) {
        this.a = b;
        this.b = ux6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ux6 ux6Var = this.b;
        switch (b) {
            case 0:
                ux6Var.dismiss();
                return;
            default:
                if (ux6Var.r.g()) {
                    ux6Var.f.getClass();
                    iy6.j(2);
                }
                ux6Var.dismiss();
                return;
        }
    }
}
