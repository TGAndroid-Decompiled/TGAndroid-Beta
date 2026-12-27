package defpackage;

import android.view.View;
public final class bg5 implements View.OnClickListener {
    public final byte a;
    public final lz7 b;

    public bg5(lz7 lz7Var, byte b) {
        this.a = b;
        this.b = lz7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        lz7 lz7Var = this.b;
        switch (b) {
            case 0:
                lz7Var.dismiss();
                return;
            default:
                lz7Var.dismiss();
                return;
        }
    }
}
