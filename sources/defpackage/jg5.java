package defpackage;

import android.view.View;
public final class jg5 implements View.OnClickListener {
    public final byte a;
    public final oz7 b;

    public jg5(oz7 oz7Var, byte b) {
        this.a = b;
        this.b = oz7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        oz7 oz7Var = this.b;
        switch (b) {
            case 0:
                oz7Var.dismiss();
                return;
            default:
                oz7Var.dismiss();
                return;
        }
    }
}
