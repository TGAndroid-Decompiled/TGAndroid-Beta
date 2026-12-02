package defpackage;

import android.view.View;
public final class so4 implements View.OnClickListener {
    public final byte a;
    public final cp4 b;

    public so4(cp4 cp4Var, byte b) {
        this.a = b;
        this.b = cp4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cp4 cp4Var = this.b;
        switch (b) {
            case 0:
                cp4Var.f();
                return;
            case 1:
                cp4Var.f();
                return;
            default:
                cp4Var.f();
                return;
        }
    }
}
