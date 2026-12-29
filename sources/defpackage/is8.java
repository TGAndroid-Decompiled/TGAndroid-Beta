package defpackage;

import android.view.View;
public final class is8 implements View.OnClickListener {
    public final byte a;
    public final h16 b;

    public is8(h16 h16Var, byte b) {
        this.a = b;
        this.b = h16Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        h16 h16Var = this.b;
        switch (b) {
            case 0:
                o41.e();
                h16Var.s();
                return;
            default:
                o41.e();
                h16Var.s();
                return;
        }
    }
}
