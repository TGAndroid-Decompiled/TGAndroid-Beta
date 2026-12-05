package defpackage;

import android.view.View;
public final class v70 implements View.OnClickListener {
    public final byte a;
    public final up8 b;

    public v70(up8 up8Var, byte b) {
        this.a = b;
        this.b = up8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        up8 up8Var = this.b;
        switch (b) {
            case 0:
                up8Var.b(true);
                return;
            case 1:
                up8Var.b(true);
                return;
            case 2:
                up8Var.b(true);
                return;
            default:
                up8Var.b(true);
                return;
        }
    }
}
