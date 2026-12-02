package defpackage;

import android.view.View;
public final class v85 implements View.OnClickListener {
    public final byte a;
    public final f95 b;

    public v85(f95 f95Var, byte b) {
        this.a = b;
        this.b = f95Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        f95 f95Var = this.b;
        switch (b) {
            case 0:
                if (!f95Var.a() && !f95Var.d) {
                    f95Var.d = false;
                    if (!f95Var.f) {
                        f95Var.f = true;
                        f95Var.b.c();
                    }
                    if (!f95Var.e) {
                        f95Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!f95Var.a() && !f95Var.d) {
                    f95Var.d = false;
                    if (!f95Var.f) {
                        f95Var.f = true;
                        f95Var.b.c();
                    }
                    if (!f95Var.e) {
                        f95Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
