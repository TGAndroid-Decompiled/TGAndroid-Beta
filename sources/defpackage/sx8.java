package defpackage;

import android.view.View;
public final class sx8 implements View.OnClickListener {
    public final byte a;
    public final y56 b;

    public sx8(y56 y56Var, byte b) {
        this.a = b;
        this.b = y56Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        y56 y56Var = this.b;
        switch (b) {
            case 0:
                w41.e();
                y56Var.s();
                return;
            default:
                w41.e();
                y56Var.s();
                return;
        }
    }
}
