package defpackage;

import android.view.View;
public final class da5 implements View.OnClickListener {
    public final byte a;
    public final na5 b;

    public da5(na5 na5Var, byte b) {
        this.a = b;
        this.b = na5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        na5 na5Var = this.b;
        switch (b) {
            case 0:
                if (!na5Var.a() && !na5Var.d) {
                    na5Var.d = false;
                    if (!na5Var.f) {
                        na5Var.f = true;
                        na5Var.b.c();
                    }
                    if (!na5Var.e) {
                        na5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!na5Var.a() && !na5Var.d) {
                    na5Var.d = false;
                    if (!na5Var.f) {
                        na5Var.f = true;
                        na5Var.b.c();
                    }
                    if (!na5Var.e) {
                        na5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
