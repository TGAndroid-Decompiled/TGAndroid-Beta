package defpackage;

import android.view.View;
public final class a65 implements View.OnClickListener {
    public final byte a;
    public final k65 b;

    public a65(k65 k65Var, byte b) {
        this.a = b;
        this.b = k65Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        k65 k65Var = this.b;
        switch (b) {
            case 0:
                if (!k65Var.a() && !k65Var.d) {
                    k65Var.d = false;
                    if (!k65Var.f) {
                        k65Var.f = true;
                        k65Var.b.c();
                    }
                    if (!k65Var.e) {
                        k65Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!k65Var.a() && !k65Var.d) {
                    k65Var.d = false;
                    if (!k65Var.f) {
                        k65Var.f = true;
                        k65Var.b.c();
                    }
                    if (!k65Var.e) {
                        k65Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
