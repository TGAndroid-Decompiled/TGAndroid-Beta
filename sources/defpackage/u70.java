package defpackage;

import android.view.View;
public final class u70 implements View.OnClickListener {
    public final byte a;
    public final lo8 b;

    public u70(lo8 lo8Var, byte b) {
        this.a = b;
        this.b = lo8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        lo8 lo8Var = this.b;
        switch (b) {
            case 0:
                lo8Var.b(true);
                return;
            case 1:
                lo8Var.b(true);
                return;
            case 2:
                lo8Var.b(true);
                return;
            default:
                lo8Var.b(true);
                return;
        }
    }
}
