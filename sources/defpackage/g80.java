package defpackage;

import android.view.View;
public final class g80 implements View.OnClickListener {
    public final byte a;
    public final bs8 b;

    public g80(bs8 bs8Var, byte b) {
        this.a = b;
        this.b = bs8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bs8 bs8Var = this.b;
        switch (b) {
            case 0:
                bs8Var.b(true);
                return;
            case 1:
                bs8Var.b(true);
                return;
            case 2:
                bs8Var.b(true);
                return;
            default:
                bs8Var.b(true);
                return;
        }
    }
}
