package defpackage;

import android.view.View;
public final class ly4 implements View.OnClickListener {
    public final byte a;
    public final ny4 b;

    public ly4(ny4 ny4Var, byte b) {
        this.a = b;
        this.b = ny4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ny4 ny4Var = this.b;
        switch (b) {
            case 0:
                ny4Var.c(null);
                return;
            default:
                ny4Var.d();
                return;
        }
    }
}
