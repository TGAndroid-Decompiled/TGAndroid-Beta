package defpackage;

import android.view.View;
public final class a07 implements View.OnClickListener {
    public final byte a;
    public final k07 b;

    public a07(k07 k07Var, byte b) {
        this.a = b;
        this.b = k07Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        k07 k07Var = this.b;
        switch (b) {
            case 0:
                k07Var.dismiss();
                return;
            default:
                if (k07Var.r.g()) {
                    k07Var.f.getClass();
                    z07.j(2);
                }
                k07Var.dismiss();
                return;
        }
    }
}
