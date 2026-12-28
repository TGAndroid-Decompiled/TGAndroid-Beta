package defpackage;

import android.view.View;
public final class q25 implements View.OnClickListener {
    public final byte a;
    public final s25 b;

    public q25(s25 s25Var, byte b) {
        this.a = b;
        this.b = s25Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        s25 s25Var = this.b;
        switch (b) {
            case 0:
                s25Var.c(null);
                return;
            default:
                s25Var.d();
                return;
        }
    }
}
