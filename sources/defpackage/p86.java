package defpackage;

import android.view.View;
public final class p86 implements View.OnClickListener {
    public final byte a;
    public final w86 b;

    public p86(w86 w86Var, byte b) {
        this.a = b;
        this.b = w86Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        w86 w86Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = w86Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                w86Var.r.a();
                return;
            case 1:
                w86Var.g();
                return;
            case 2:
                o8 o8Var2 = w86Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                w86Var.d();
                return;
            default:
                w86Var.r.l();
                return;
        }
    }
}
