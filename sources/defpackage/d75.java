package defpackage;

import android.view.View;
public final class d75 implements View.OnClickListener {
    public final byte a;
    public final n75 b;

    public d75(n75 n75Var, byte b) {
        this.a = b;
        this.b = n75Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        n75 n75Var = this.b;
        switch (b) {
            case 0:
                if (!n75Var.a() && !n75Var.d) {
                    n75Var.d = false;
                    if (!n75Var.f) {
                        n75Var.f = true;
                        n75Var.b.c();
                    }
                    if (!n75Var.e) {
                        n75Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!n75Var.a() && !n75Var.d) {
                    n75Var.d = false;
                    if (!n75Var.f) {
                        n75Var.f = true;
                        n75Var.b.c();
                    }
                    if (!n75Var.e) {
                        n75Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
