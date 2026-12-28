package defpackage;

import android.view.View;
public final class vc5 implements View.OnClickListener {
    public final byte a;
    public final fd5 b;

    public vc5(fd5 fd5Var, byte b) {
        this.a = b;
        this.b = fd5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        fd5 fd5Var = this.b;
        switch (b) {
            case 0:
                if (!fd5Var.a() && !fd5Var.d) {
                    fd5Var.d = false;
                    if (!fd5Var.f) {
                        fd5Var.f = true;
                        fd5Var.b.c();
                    }
                    if (!fd5Var.e) {
                        fd5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!fd5Var.a() && !fd5Var.d) {
                    fd5Var.d = false;
                    if (!fd5Var.f) {
                        fd5Var.f = true;
                        fd5Var.b.c();
                    }
                    if (!fd5Var.e) {
                        fd5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
