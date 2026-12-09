package defpackage;

import android.view.View;
public final class pa5 implements View.OnClickListener {
    public final byte a;
    public final za5 b;

    public pa5(za5 za5Var, byte b) {
        this.a = b;
        this.b = za5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        za5 za5Var = this.b;
        switch (b) {
            case 0:
                if (!za5Var.a() && !za5Var.d) {
                    za5Var.d = false;
                    if (!za5Var.f) {
                        za5Var.f = true;
                        za5Var.b.c();
                    }
                    if (!za5Var.e) {
                        za5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!za5Var.a() && !za5Var.d) {
                    za5Var.d = false;
                    if (!za5Var.f) {
                        za5Var.f = true;
                        za5Var.b.c();
                    }
                    if (!za5Var.e) {
                        za5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
