package defpackage;

import android.view.View;
public final class h70 implements View.OnClickListener {
    public final byte a;
    public final wn8 b;

    public h70(wn8 wn8Var, byte b) {
        this.a = b;
        this.b = wn8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        wn8 wn8Var = this.b;
        switch (b) {
            case 0:
                wn8Var.b(true);
                return;
            case 1:
                wn8Var.b(true);
                return;
            case 2:
                wn8Var.b(true);
                return;
            default:
                wn8Var.b(true);
                return;
        }
    }
}
