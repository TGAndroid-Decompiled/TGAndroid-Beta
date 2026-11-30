package defpackage;

import android.view.View;
public final class so7 implements View.OnClickListener {
    public final byte a;
    public final ep7 b;

    public so7(ep7 ep7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.finishPreviewFragment();
                return;
            default:
                ep7Var.T0();
                return;
        }
    }
}
