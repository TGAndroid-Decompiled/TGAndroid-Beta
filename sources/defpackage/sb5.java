package defpackage;

import android.view.View;
public final class sb5 implements View.OnClickListener {
    public final byte a;
    public final cc5 b;

    public sb5(cc5 cc5Var, byte b) {
        this.a = b;
        this.b = cc5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cc5 cc5Var = this.b;
        switch (b) {
            case 0:
                if (!cc5Var.a() && !cc5Var.d) {
                    cc5Var.d = false;
                    if (!cc5Var.f) {
                        cc5Var.f = true;
                        cc5Var.b.c();
                    }
                    if (!cc5Var.e) {
                        cc5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!cc5Var.a() && !cc5Var.d) {
                    cc5Var.d = false;
                    if (!cc5Var.f) {
                        cc5Var.f = true;
                        cc5Var.b.c();
                    }
                    if (!cc5Var.e) {
                        cc5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
