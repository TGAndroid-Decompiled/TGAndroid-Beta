package defpackage;

import android.view.View;
public final class a85 implements View.OnClickListener {
    public final byte a;
    public final k85 b;

    public a85(k85 k85Var, byte b) {
        this.a = b;
        this.b = k85Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        k85 k85Var = this.b;
        switch (b) {
            case 0:
                if (!k85Var.a() && !k85Var.d) {
                    k85Var.d = false;
                    if (!k85Var.f) {
                        k85Var.f = true;
                        k85Var.b.c();
                    }
                    if (!k85Var.e) {
                        k85Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!k85Var.a() && !k85Var.d) {
                    k85Var.d = false;
                    if (!k85Var.f) {
                        k85Var.f = true;
                        k85Var.b.c();
                    }
                    if (!k85Var.e) {
                        k85Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
