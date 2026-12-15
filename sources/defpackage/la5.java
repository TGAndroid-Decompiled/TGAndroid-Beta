package defpackage;

import android.view.View;
public final class la5 implements View.OnClickListener {
    public final byte a;
    public final as7 b;

    public la5(as7 as7Var, byte b) {
        this.a = b;
        this.b = as7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        as7 as7Var = this.b;
        switch (b) {
            case 0:
                as7Var.dismiss();
                return;
            default:
                as7Var.dismiss();
                return;
        }
    }
}
