package defpackage;

import android.view.View;
public final class gz4 implements View.OnClickListener {
    public final byte a;
    public final iz4 b;

    public gz4(iz4 iz4Var, byte b) {
        this.a = b;
        this.b = iz4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        iz4 iz4Var = this.b;
        switch (b) {
            case 0:
                iz4Var.c(null);
                return;
            default:
                iz4Var.d();
                return;
        }
    }
}
