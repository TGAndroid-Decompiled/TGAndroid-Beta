package defpackage;

import android.view.View;
public final class fz4 implements View.OnClickListener {
    public final byte a;
    public final hz4 b;

    public fz4(hz4 hz4Var, byte b) {
        this.a = b;
        this.b = hz4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        hz4 hz4Var = this.b;
        switch (b) {
            case 0:
                hz4Var.c(null);
                return;
            default:
                hz4Var.d();
                return;
        }
    }
}
