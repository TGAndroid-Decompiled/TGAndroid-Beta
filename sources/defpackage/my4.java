package defpackage;

import android.view.View;
public final class my4 implements View.OnClickListener {
    public final byte a;
    public final oy4 b;

    public my4(oy4 oy4Var, byte b) {
        this.a = b;
        this.b = oy4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        oy4 oy4Var = this.b;
        switch (b) {
            case 0:
                oy4Var.c(null);
                return;
            default:
                oy4Var.d();
                return;
        }
    }
}
