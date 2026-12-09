package defpackage;

import android.view.View;
public final class jp4 implements View.OnClickListener {
    public final byte a;
    public final tp4 b;

    public jp4(tp4 tp4Var, byte b) {
        this.a = b;
        this.b = tp4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        tp4 tp4Var = this.b;
        switch (b) {
            case 0:
                tp4Var.f();
                return;
            case 1:
                tp4Var.f();
                return;
            default:
                tp4Var.f();
                return;
        }
    }
}
