package defpackage;

import android.view.View;
public final class h70 implements View.OnClickListener {
    public final byte a;
    public final tn8 b;

    public h70(tn8 tn8Var, byte b) {
        this.a = b;
        this.b = tn8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        tn8 tn8Var = this.b;
        switch (b) {
            case 0:
                tn8Var.b(true);
                return;
            case 1:
                tn8Var.b(true);
                return;
            case 2:
                tn8Var.b(true);
                return;
            default:
                tn8Var.b(true);
                return;
        }
    }
}
