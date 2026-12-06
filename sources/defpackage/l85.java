package defpackage;

import android.view.View;
public final class l85 implements View.OnClickListener {
    public final byte a;
    public final dq7 b;

    public l85(dq7 dq7Var, byte b) {
        this.a = b;
        this.b = dq7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        dq7 dq7Var = this.b;
        switch (b) {
            case 0:
                dq7Var.dismiss();
                return;
            default:
                dq7Var.dismiss();
                return;
        }
    }
}
