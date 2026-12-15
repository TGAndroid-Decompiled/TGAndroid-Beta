package defpackage;

import android.view.View;
public final class mb5 implements View.OnClickListener {
    public final byte a;
    public final wb5 b;

    public mb5(wb5 wb5Var, byte b) {
        this.a = b;
        this.b = wb5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        wb5 wb5Var = this.b;
        switch (b) {
            case 0:
                if (!wb5Var.a() && !wb5Var.d) {
                    wb5Var.d = false;
                    if (!wb5Var.f) {
                        wb5Var.f = true;
                        wb5Var.b.c();
                    }
                    if (!wb5Var.e) {
                        wb5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!wb5Var.a() && !wb5Var.d) {
                    wb5Var.d = false;
                    if (!wb5Var.f) {
                        wb5Var.f = true;
                        wb5Var.b.c();
                    }
                    if (!wb5Var.e) {
                        wb5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
