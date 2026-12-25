package defpackage;

import android.view.View;
public final class mz7 implements View.OnClickListener {
    public final byte a;
    public final o08 b;

    public mz7(o08 o08Var, byte b) {
        this.a = b;
        this.b = o08Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        o08 o08Var = this.b;
        switch (b) {
            case 0:
                o08Var.k1();
                return;
            default:
                o08Var.finishPreviewFragment();
                return;
        }
    }
}
