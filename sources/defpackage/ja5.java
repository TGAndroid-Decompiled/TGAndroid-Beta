package defpackage;

import android.view.View;
public final class ja5 implements View.OnClickListener {
    public final byte a;
    public final yr7 b;

    public ja5(yr7 yr7Var, byte b) {
        this.a = b;
        this.b = yr7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        yr7 yr7Var = this.b;
        switch (b) {
            case 0:
                yr7Var.dismiss();
                return;
            default:
                yr7Var.dismiss();
                return;
        }
    }
}
