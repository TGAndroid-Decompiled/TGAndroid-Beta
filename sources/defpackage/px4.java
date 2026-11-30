package defpackage;

import android.view.View;
public final class px4 implements View.OnClickListener {
    public final byte a;
    public final rx4 b;

    public px4(rx4 rx4Var, byte b) {
        this.a = b;
        this.b = rx4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rx4 rx4Var = this.b;
        switch (b) {
            case 0:
                rx4Var.c(null);
                return;
            default:
                rx4Var.d();
                return;
        }
    }
}
