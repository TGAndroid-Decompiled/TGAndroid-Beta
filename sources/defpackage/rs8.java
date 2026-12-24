package defpackage;

import android.view.View;
public final class rs8 implements View.OnClickListener {
    public final byte a;
    public final g16 b;

    public rs8(g16 g16Var, byte b) {
        this.a = b;
        this.b = g16Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        g16 g16Var = this.b;
        switch (b) {
            case 0:
                b41.e();
                g16Var.s();
                return;
            default:
                b41.e();
                g16Var.s();
                return;
        }
    }
}
