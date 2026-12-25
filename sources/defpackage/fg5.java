package defpackage;

import android.view.View;
public final class fg5 implements View.OnClickListener {
    public final byte a;
    public final az7 b;

    public fg5(az7 az7Var, byte b) {
        this.a = b;
        this.b = az7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        az7 az7Var = this.b;
        switch (b) {
            case 0:
                az7Var.dismiss();
                return;
            default:
                az7Var.dismiss();
                return;
        }
    }
}
