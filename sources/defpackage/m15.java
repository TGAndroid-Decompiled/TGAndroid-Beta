package defpackage;

import android.view.View;
public final class m15 implements View.OnClickListener {
    public final byte a;
    public final o15 b;

    public m15(o15 o15Var, byte b) {
        this.a = b;
        this.b = o15Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        o15 o15Var = this.b;
        switch (b) {
            case 0:
                o15Var.c(null);
                return;
            default:
                o15Var.d();
                return;
        }
    }
}
