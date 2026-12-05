package defpackage;

import android.view.View;
public final class e95 implements View.OnClickListener {
    public final byte a;
    public final o95 b;

    public e95(o95 o95Var, byte b) {
        this.a = b;
        this.b = o95Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        o95 o95Var = this.b;
        switch (b) {
            case 0:
                if (!o95Var.a() && !o95Var.d) {
                    o95Var.d = false;
                    if (!o95Var.f) {
                        o95Var.f = true;
                        o95Var.b.c();
                    }
                    if (!o95Var.e) {
                        o95Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!o95Var.a() && !o95Var.d) {
                    o95Var.d = false;
                    if (!o95Var.f) {
                        o95Var.f = true;
                        o95Var.b.c();
                    }
                    if (!o95Var.e) {
                        o95Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
