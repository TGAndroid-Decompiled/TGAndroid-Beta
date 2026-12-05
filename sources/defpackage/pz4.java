package defpackage;

import android.view.View;
public final class pz4 implements View.OnClickListener {
    public final byte a;
    public final rz4 b;

    public pz4(rz4 rz4Var, byte b) {
        this.a = b;
        this.b = rz4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rz4 rz4Var = this.b;
        switch (b) {
            case 0:
                rz4Var.c(null);
                return;
            default:
                rz4Var.d();
                return;
        }
    }
}
