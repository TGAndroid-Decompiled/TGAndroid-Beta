package defpackage;

import android.view.View;
public final class f85 implements View.OnClickListener {
    public final byte a;
    public final xp7 b;

    public f85(xp7 xp7Var, byte b) {
        this.a = b;
        this.b = xp7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        xp7 xp7Var = this.b;
        switch (b) {
            case 0:
                xp7Var.dismiss();
                return;
            default:
                xp7Var.dismiss();
                return;
        }
    }
}
