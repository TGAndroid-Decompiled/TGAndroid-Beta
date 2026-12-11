package defpackage;

import android.view.View;
public final class t07 implements View.OnClickListener {
    public final byte a;
    public final d17 b;

    public t07(d17 d17Var, byte b) {
        this.a = b;
        this.b = d17Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        d17 d17Var = this.b;
        switch (b) {
            case 0:
                d17Var.dismiss();
                return;
            default:
                if (d17Var.r.g()) {
                    d17Var.f.getClass();
                    r17.j(2);
                }
                d17Var.dismiss();
                return;
        }
    }
}
