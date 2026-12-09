package defpackage;

import android.view.View;
public final class f80 implements View.OnClickListener {
    public final byte a;
    public final hr8 b;

    public f80(hr8 hr8Var, byte b) {
        this.a = b;
        this.b = hr8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        hr8 hr8Var = this.b;
        switch (b) {
            case 0:
                hr8Var.b(true);
                return;
            case 1:
                hr8Var.b(true);
                return;
            case 2:
                hr8Var.b(true);
                return;
            default:
                hr8Var.b(true);
                return;
        }
    }
}
