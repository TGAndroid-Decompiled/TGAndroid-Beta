package defpackage;

import android.view.View;
public final class v75 implements View.OnClickListener {
    public final byte a;
    public final lp7 b;

    public v75(lp7 lp7Var, byte b) {
        this.a = b;
        this.b = lp7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        lp7 lp7Var = this.b;
        switch (b) {
            case 0:
                lp7Var.dismiss();
                return;
            default:
                lp7Var.dismiss();
                return;
        }
    }
}
