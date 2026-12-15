package defpackage;

import android.view.View;
public final class p15 implements View.OnClickListener {
    public final byte a;
    public final r15 b;

    public p15(r15 r15Var, byte b) {
        this.a = b;
        this.b = r15Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        r15 r15Var = this.b;
        switch (b) {
            case 0:
                r15Var.c(null);
                return;
            default:
                r15Var.d();
                return;
        }
    }
}
