package defpackage;

import android.view.View;
public final class eh5 implements View.OnClickListener {
    public final byte a;
    public final oh5 b;

    public eh5(oh5 oh5Var, byte b) {
        this.a = b;
        this.b = oh5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        oh5 oh5Var = this.b;
        switch (b) {
            case 0:
                if (!oh5Var.a() && !oh5Var.d) {
                    oh5Var.d = false;
                    if (!oh5Var.f) {
                        oh5Var.f = true;
                        oh5Var.b.c();
                    }
                    if (!oh5Var.e) {
                        oh5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!oh5Var.a() && !oh5Var.d) {
                    oh5Var.d = false;
                    if (!oh5Var.f) {
                        oh5Var.f = true;
                        oh5Var.b.c();
                    }
                    if (!oh5Var.e) {
                        oh5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
