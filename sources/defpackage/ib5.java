package defpackage;

import android.view.View;
public final class ib5 implements View.OnClickListener {
    public final byte a;
    public final sb5 b;

    public ib5(sb5 sb5Var, byte b) {
        this.a = b;
        this.b = sb5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sb5 sb5Var = this.b;
        switch (b) {
            case 0:
                if (!sb5Var.a() && !sb5Var.d) {
                    sb5Var.d = false;
                    if (!sb5Var.f) {
                        sb5Var.f = true;
                        sb5Var.b.c();
                    }
                    if (!sb5Var.e) {
                        sb5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!sb5Var.a() && !sb5Var.d) {
                    sb5Var.d = false;
                    if (!sb5Var.f) {
                        sb5Var.f = true;
                        sb5Var.b.c();
                    }
                    if (!sb5Var.e) {
                        sb5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
