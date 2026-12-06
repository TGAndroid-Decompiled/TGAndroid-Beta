package defpackage;

import android.view.View;
public final class k95 implements View.OnClickListener {
    public final byte a;
    public final u95 b;

    public k95(u95 u95Var, byte b) {
        this.a = b;
        this.b = u95Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        u95 u95Var = this.b;
        switch (b) {
            case 0:
                if (!u95Var.a() && !u95Var.d) {
                    u95Var.d = false;
                    if (!u95Var.f) {
                        u95Var.f = true;
                        u95Var.b.c();
                    }
                    if (!u95Var.e) {
                        u95Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!u95Var.a() && !u95Var.d) {
                    u95Var.d = false;
                    if (!u95Var.f) {
                        u95Var.f = true;
                        u95Var.b.c();
                    }
                    if (!u95Var.e) {
                        u95Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
