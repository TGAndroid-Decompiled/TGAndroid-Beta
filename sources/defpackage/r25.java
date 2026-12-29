package defpackage;

import android.view.View;
public final class r25 implements View.OnClickListener {
    public final byte a;
    public final t25 b;

    public r25(t25 t25Var, byte b) {
        this.a = b;
        this.b = t25Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        t25 t25Var = this.b;
        switch (b) {
            case 0:
                t25Var.c(null);
                return;
            default:
                t25Var.d();
                return;
        }
    }
}
