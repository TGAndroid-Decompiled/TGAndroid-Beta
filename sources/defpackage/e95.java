package defpackage;

import android.view.View;
public final class e95 implements View.OnClickListener {
    public final byte a;
    public final ep7 b;

    public e95(ep7 ep7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.dismiss();
                return;
            default:
                ep7Var.dismiss();
                return;
        }
    }
}
