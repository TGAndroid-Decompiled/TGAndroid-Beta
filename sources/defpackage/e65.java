package defpackage;

import android.view.View;
public final class e65 implements View.OnClickListener {
    public final byte a;
    public final wn7 b;

    public e65(wn7 wn7Var, byte b) {
        this.a = b;
        this.b = wn7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        wn7 wn7Var = this.b;
        switch (b) {
            case 0:
                wn7Var.dismiss();
                return;
            default:
                wn7Var.dismiss();
                return;
        }
    }
}
