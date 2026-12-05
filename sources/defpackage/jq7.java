package defpackage;

import android.view.View;
public final class jq7 implements View.OnClickListener {
    public final byte a;
    public final lr7 b;

    public jq7(lr7 lr7Var, byte b) {
        this.a = b;
        this.b = lr7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        lr7 lr7Var = this.b;
        switch (b) {
            case 0:
                lr7Var.c1();
                return;
            default:
                lr7Var.finishPreviewFragment();
                return;
        }
    }
}
