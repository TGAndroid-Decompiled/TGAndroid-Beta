package defpackage;

import android.view.View;
public final class ih5 implements View.OnClickListener {
    public final byte a;
    public final sh5 b;

    public ih5(sh5 sh5Var, byte b) {
        this.a = b;
        this.b = sh5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sh5 sh5Var = this.b;
        switch (b) {
            case 0:
                if (!sh5Var.a() && !sh5Var.d) {
                    sh5Var.d = false;
                    if (!sh5Var.f) {
                        sh5Var.f = true;
                        sh5Var.b.c();
                    }
                    if (!sh5Var.e) {
                        sh5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!sh5Var.a() && !sh5Var.d) {
                    sh5Var.d = false;
                    if (!sh5Var.f) {
                        sh5Var.f = true;
                        sh5Var.b.c();
                    }
                    if (!sh5Var.e) {
                        sh5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
