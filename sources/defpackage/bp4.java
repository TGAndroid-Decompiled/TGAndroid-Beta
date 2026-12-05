package defpackage;

import android.view.View;
public final class bp4 implements View.OnClickListener {
    public final byte a;
    public final lp4 b;

    public bp4(lp4 lp4Var, byte b) {
        this.a = b;
        this.b = lp4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        lp4 lp4Var = this.b;
        switch (b) {
            case 0:
                lp4Var.f();
                return;
            case 1:
                lp4Var.f();
                return;
            default:
                lp4Var.f();
                return;
        }
    }
}
