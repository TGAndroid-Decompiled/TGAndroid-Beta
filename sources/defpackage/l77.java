package defpackage;

import android.view.View;
public final class l77 implements View.OnClickListener {
    public final byte a;
    public final v77 b;

    public l77(v77 v77Var, byte b) {
        this.a = b;
        this.b = v77Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        v77 v77Var = this.b;
        switch (b) {
            case 0:
                v77Var.dismiss();
                return;
            default:
                if (v77Var.r.g()) {
                    v77Var.f.getClass();
                    j87.j(2);
                }
                v77Var.dismiss();
                return;
        }
    }
}
