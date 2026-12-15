package defpackage;

import android.view.View;
public final class n15 implements View.OnClickListener {
    public final byte a;
    public final p15 b;

    public n15(p15 p15Var, byte b) {
        this.a = b;
        this.b = p15Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        p15 p15Var = this.b;
        switch (b) {
            case 0:
                p15Var.c(null);
                return;
            default:
                p15Var.d();
                return;
        }
    }
}
