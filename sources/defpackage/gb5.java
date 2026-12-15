package defpackage;

import android.view.View;
public final class gb5 implements View.OnClickListener {
    public final byte a;
    public final qb5 b;

    public gb5(qb5 qb5Var, byte b) {
        this.a = b;
        this.b = qb5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qb5 qb5Var = this.b;
        switch (b) {
            case 0:
                if (!qb5Var.a() && !qb5Var.d) {
                    qb5Var.d = false;
                    if (!qb5Var.f) {
                        qb5Var.f = true;
                        qb5Var.b.c();
                    }
                    if (!qb5Var.e) {
                        qb5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!qb5Var.a() && !qb5Var.d) {
                    qb5Var.d = false;
                    if (!qb5Var.f) {
                        qb5Var.f = true;
                        qb5Var.b.c();
                    }
                    if (!qb5Var.e) {
                        qb5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
