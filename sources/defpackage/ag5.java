package defpackage;

import android.view.View;
public final class ag5 implements View.OnClickListener {
    public final byte a;
    public final lg5 b;

    public ag5(lg5 lg5Var, byte b) {
        this.a = b;
        this.b = lg5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        lg5 lg5Var = this.b;
        switch (b) {
            case 0:
                if (!lg5Var.a() && !lg5Var.d) {
                    lg5Var.d = false;
                    if (!lg5Var.f) {
                        lg5Var.f = true;
                        lg5Var.b.c();
                    }
                    if (!lg5Var.e) {
                        lg5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!lg5Var.a() && !lg5Var.d) {
                    lg5Var.d = false;
                    if (!lg5Var.f) {
                        lg5Var.f = true;
                        lg5Var.b.c();
                    }
                    if (!lg5Var.e) {
                        lg5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
