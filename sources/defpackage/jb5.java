package defpackage;

import android.view.View;
public final class jb5 implements View.OnClickListener {
    public final byte a;
    public final tb5 b;

    public jb5(tb5 tb5Var, byte b) {
        this.a = b;
        this.b = tb5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        tb5 tb5Var = this.b;
        switch (b) {
            case 0:
                if (!tb5Var.a() && !tb5Var.d) {
                    tb5Var.d = false;
                    if (!tb5Var.f) {
                        tb5Var.f = true;
                        tb5Var.b.c();
                    }
                    if (!tb5Var.e) {
                        tb5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!tb5Var.a() && !tb5Var.d) {
                    tb5Var.d = false;
                    if (!tb5Var.f) {
                        tb5Var.f = true;
                        tb5Var.b.c();
                    }
                    if (!tb5Var.e) {
                        tb5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
