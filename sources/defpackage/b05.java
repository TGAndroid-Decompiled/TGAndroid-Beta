package defpackage;

import android.view.View;
public final class b05 implements View.OnClickListener {
    public final byte a;
    public final d05 b;

    public b05(d05 d05Var, byte b) {
        this.a = b;
        this.b = d05Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        d05 d05Var = this.b;
        switch (b) {
            case 0:
                d05Var.c(null);
                return;
            default:
                d05Var.d();
                return;
        }
    }
}
