package defpackage;

import android.view.View;
public final class ks7 implements View.OnClickListener {
    public final byte a;
    public final nt7 b;

    public ks7(nt7 nt7Var, byte b) {
        this.a = b;
        this.b = nt7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                nt7Var.g1();
                return;
            default:
                nt7Var.finishPreviewFragment();
                return;
        }
    }
}
