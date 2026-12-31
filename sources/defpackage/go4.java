package defpackage;

import android.view.View;
public final class go4 implements View.OnClickListener {
    public final byte a;
    public final qo4 b;

    public go4(qo4 qo4Var, byte b) {
        this.a = b;
        this.b = qo4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qo4 qo4Var = this.b;
        switch (b) {
            case 0:
                qo4Var.f();
                return;
            case 1:
                qo4Var.f();
                return;
            default:
                qo4Var.f();
                return;
        }
    }
}
