package defpackage;

import android.view.View;
public final class bn4 implements View.OnClickListener {
    public final byte a;
    public final ln4 b;

    public bn4(ln4 ln4Var, byte b) {
        this.a = b;
        this.b = ln4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ln4 ln4Var = this.b;
        switch (b) {
            case 0:
                ln4Var.f();
                return;
            case 1:
                ln4Var.f();
                return;
            default:
                ln4Var.f();
                return;
        }
    }
}
