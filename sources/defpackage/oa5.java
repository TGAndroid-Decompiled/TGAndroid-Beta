package defpackage;

import android.view.View;
public final class oa5 implements View.OnClickListener {
    public final byte a;
    public final ya5 b;

    public oa5(ya5 ya5Var, byte b) {
        this.a = b;
        this.b = ya5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ya5 ya5Var = this.b;
        switch (b) {
            case 0:
                if (!ya5Var.a() && !ya5Var.d) {
                    ya5Var.d = false;
                    if (!ya5Var.f) {
                        ya5Var.f = true;
                        ya5Var.b.c();
                    }
                    if (!ya5Var.e) {
                        ya5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!ya5Var.a() && !ya5Var.d) {
                    ya5Var.d = false;
                    if (!ya5Var.f) {
                        ya5Var.f = true;
                        ya5Var.b.c();
                    }
                    if (!ya5Var.e) {
                        ya5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
