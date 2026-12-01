package defpackage;

import android.view.View;
public final class sp7 implements View.OnClickListener {
    public final byte a;
    public final gq7 b;

    public sp7(gq7 gq7Var, byte b) {
        this.a = b;
        this.b = gq7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        gq7 gq7Var = this.b;
        switch (b) {
            case 0:
                gq7Var.finishPreviewFragment();
                return;
            default:
                gq7Var.V0();
                return;
        }
    }
}
