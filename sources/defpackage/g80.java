package defpackage;

import android.view.View;
public final class g80 implements View.OnClickListener {
    public final byte a;
    public final as8 b;

    public g80(as8 as8Var, byte b) {
        this.a = b;
        this.b = as8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        as8 as8Var = this.b;
        switch (b) {
            case 0:
                as8Var.b(true);
                return;
            case 1:
                as8Var.b(true);
                return;
            case 2:
                as8Var.b(true);
                return;
            default:
                as8Var.b(true);
                return;
        }
    }
}
