package defpackage;

import android.view.View;
public final class gs7 implements View.OnClickListener {
    public final byte a;
    public final jt7 b;

    public gs7(jt7 jt7Var, byte b) {
        this.a = b;
        this.b = jt7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jt7 jt7Var = this.b;
        switch (b) {
            case 0:
                jt7Var.g1();
                return;
            default:
                jt7Var.finishPreviewFragment();
                return;
        }
    }
}
