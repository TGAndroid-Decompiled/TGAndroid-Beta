package defpackage;

import android.view.View;
public final class b85 implements View.OnClickListener {
    public final byte a;
    public final l85 b;

    public b85(l85 l85Var, byte b) {
        this.a = b;
        this.b = l85Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        l85 l85Var = this.b;
        switch (b) {
            case 0:
                if (!l85Var.a() && !l85Var.d) {
                    l85Var.d = false;
                    if (!l85Var.f) {
                        l85Var.f = true;
                        l85Var.b.c();
                    }
                    if (!l85Var.e) {
                        l85Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!l85Var.a() && !l85Var.d) {
                    l85Var.d = false;
                    if (!l85Var.f) {
                        l85Var.f = true;
                        l85Var.b.c();
                    }
                    if (!l85Var.e) {
                        l85Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
