package defpackage;

import android.view.View;
public final class uz6 implements View.OnClickListener {
    public final byte a;
    public final e07 b;

    public uz6(e07 e07Var, byte b) {
        this.a = b;
        this.b = e07Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        e07 e07Var = this.b;
        switch (b) {
            case 0:
                e07Var.dismiss();
                return;
            default:
                if (e07Var.r.g()) {
                    e07Var.f.getClass();
                    t07.j(2);
                }
                e07Var.dismiss();
                return;
        }
    }
}
