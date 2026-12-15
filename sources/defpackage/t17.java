package defpackage;

import android.view.View;
public final class t17 implements View.OnClickListener {
    public final byte a;
    public final d27 b;

    public t17(d27 d27Var, byte b) {
        this.a = b;
        this.b = d27Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        d27 d27Var = this.b;
        switch (b) {
            case 0:
                d27Var.dismiss();
                return;
            default:
                if (d27Var.r.g()) {
                    d27Var.f.getClass();
                    r27.j(2);
                }
                d27Var.dismiss();
                return;
        }
    }
}
