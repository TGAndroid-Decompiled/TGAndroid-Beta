package defpackage;

import android.view.View;
public final class tu4 implements View.OnClickListener {
    public final byte a;
    public final dv4 b;

    public tu4(dv4 dv4Var, byte b) {
        this.a = b;
        this.b = dv4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        dv4 dv4Var = this.b;
        switch (b) {
            case 0:
                dv4Var.f();
                return;
            case 1:
                dv4Var.f();
                return;
            default:
                dv4Var.f();
                return;
        }
    }
}
