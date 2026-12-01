package defpackage;

import android.view.View;
public final class tm8 implements View.OnClickListener {
    public final byte a;
    public final ix5 b;

    public tm8(ix5 ix5Var, byte b) {
        this.a = b;
        this.b = ix5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ix5 ix5Var = this.b;
        switch (b) {
            case 0:
                h31.e();
                ix5Var.s();
                return;
            default:
                h31.e();
                ix5Var.s();
                return;
        }
    }
}
