package defpackage;

import android.view.View;
public final class oy7 implements View.OnClickListener {
    public final byte a;
    public final pz7 b;

    public oy7(pz7 pz7Var, byte b) {
        this.a = b;
        this.b = pz7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        pz7 pz7Var = this.b;
        switch (b) {
            case 0:
                pz7Var.n1();
                return;
            default:
                pz7Var.finishPreviewFragment();
                return;
        }
    }
}
