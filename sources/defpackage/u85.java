package defpackage;

import android.view.View;
public final class u85 implements View.OnClickListener {
    public final byte a;
    public final e95 b;

    public u85(e95 e95Var, byte b) {
        this.a = b;
        this.b = e95Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        e95 e95Var = this.b;
        switch (b) {
            case 0:
                if (!e95Var.a() && !e95Var.d) {
                    e95Var.d = false;
                    if (!e95Var.f) {
                        e95Var.f = true;
                        e95Var.b.c();
                    }
                    if (!e95Var.e) {
                        e95Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!e95Var.a() && !e95Var.d) {
                    e95Var.d = false;
                    if (!e95Var.f) {
                        e95Var.f = true;
                        e95Var.b.c();
                    }
                    if (!e95Var.e) {
                        e95Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
