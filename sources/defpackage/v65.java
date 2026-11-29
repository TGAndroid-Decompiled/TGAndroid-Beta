package defpackage;

import android.view.View;
public final class v65 implements View.OnClickListener {
    public final byte a;
    public final f75 b;

    public v65(f75 f75Var, byte b) {
        this.a = b;
        this.b = f75Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        f75 f75Var = this.b;
        switch (b) {
            case 0:
                if (!f75Var.a() && !f75Var.d) {
                    f75Var.d = false;
                    if (!f75Var.f) {
                        f75Var.f = true;
                        f75Var.b.c();
                    }
                    if (!f75Var.e) {
                        f75Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!f75Var.a() && !f75Var.d) {
                    f75Var.d = false;
                    if (!f75Var.f) {
                        f75Var.f = true;
                        f75Var.b.c();
                    }
                    if (!f75Var.e) {
                        f75Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
