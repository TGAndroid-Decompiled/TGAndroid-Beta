package defpackage;

import android.view.View;
public final class ms7 implements View.OnClickListener {
    public final byte a;
    public final pt7 b;

    public ms7(pt7 pt7Var, byte b) {
        this.a = b;
        this.b = pt7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                pt7Var.g1();
                return;
            default:
                pt7Var.finishPreviewFragment();
                return;
        }
    }
}
