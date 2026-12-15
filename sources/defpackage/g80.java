package defpackage;

import android.view.View;
public final class g80 implements View.OnClickListener {
    public final byte a;
    public final ds8 b;

    public g80(ds8 ds8Var, byte b) {
        this.a = b;
        this.b = ds8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ds8 ds8Var = this.b;
        switch (b) {
            case 0:
                ds8Var.b(true);
                return;
            case 1:
                ds8Var.b(true);
                return;
            case 2:
                ds8Var.b(true);
                return;
            default:
                ds8Var.b(true);
                return;
        }
    }
}
