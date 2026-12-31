package defpackage;

import android.view.View;
public final class c7 implements View.OnClickListener {
    public final byte a;
    public final c8 b;

    public c7(c8 c8Var, byte b) {
        this.a = b;
        this.b = c8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        c8 c8Var = this.b;
        switch (b) {
            case 0:
                c8Var.b();
                return;
            default:
                c8Var.b();
                return;
        }
    }
}
