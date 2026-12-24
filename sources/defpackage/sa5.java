package defpackage;

import android.view.View;
public final class sa5 implements View.OnClickListener {
    public final byte a;
    public final ct7 b;

    public sa5(ct7 ct7Var, byte b) {
        this.a = b;
        this.b = ct7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ct7 ct7Var = this.b;
        switch (b) {
            case 0:
                ct7Var.dismiss();
                return;
            default:
                ct7Var.dismiss();
                return;
        }
    }
}
