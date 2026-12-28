package defpackage;

import android.view.View;
public final class r17 implements View.OnClickListener {
    public final byte a;
    public final b27 b;

    public r17(b27 b27Var, byte b) {
        this.a = b;
        this.b = b27Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        b27 b27Var = this.b;
        switch (b) {
            case 0:
                b27Var.dismiss();
                return;
            default:
                if (b27Var.r.g()) {
                    b27Var.f.getClass();
                    q27.j(2);
                }
                b27Var.dismiss();
                return;
        }
    }
}
