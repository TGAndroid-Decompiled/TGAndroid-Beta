package defpackage;

import android.view.View;
public final class r65 implements View.OnClickListener {
    public final byte a;
    public final t65 b;

    public r65(t65 t65Var, byte b) {
        this.a = b;
        this.b = t65Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        t65 t65Var = this.b;
        switch (b) {
            case 0:
                t65Var.c(null);
                return;
            default:
                t65Var.d();
                return;
        }
    }
}
