package defpackage;

import android.view.View;
public final class py6 implements View.OnClickListener {
    public final byte a;
    public final zy6 b;

    public py6(zy6 zy6Var, byte b) {
        this.a = b;
        this.b = zy6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zy6 zy6Var = this.b;
        switch (b) {
            case 0:
                zy6Var.dismiss();
                return;
            default:
                if (zy6Var.r.g()) {
                    zy6Var.f.getClass();
                    oz6.j(2);
                }
                zy6Var.dismiss();
                return;
        }
    }
}
