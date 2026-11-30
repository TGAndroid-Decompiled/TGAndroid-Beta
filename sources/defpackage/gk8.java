package defpackage;

import android.view.View;
public final class gk8 implements View.OnClickListener {
    public final byte a;
    public final gv5 b;

    public gk8(gv5 gv5Var, byte b) {
        this.a = b;
        this.b = gv5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        gv5 gv5Var = this.b;
        switch (b) {
            case 0:
                w21.e();
                gv5Var.s();
                return;
            default:
                w21.e();
                gv5Var.s();
                return;
        }
    }
}
