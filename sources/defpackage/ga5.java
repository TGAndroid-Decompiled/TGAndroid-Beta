package defpackage;

import android.view.View;
public final class ga5 implements View.OnClickListener {
    public final byte a;
    public final ur7 b;

    public ga5(ur7 ur7Var, byte b) {
        this.a = b;
        this.b = ur7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ur7 ur7Var = this.b;
        switch (b) {
            case 0:
                ur7Var.dismiss();
                return;
            default:
                ur7Var.dismiss();
                return;
        }
    }
}
