package defpackage;

import android.view.View;
public final class nn7 implements View.OnClickListener {
    public final byte a;
    public final zn7 b;

    public nn7(zn7 zn7Var, byte b) {
        this.a = b;
        this.b = zn7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zn7 zn7Var = this.b;
        switch (b) {
            case 0:
                zn7Var.finishPreviewFragment();
                return;
            default:
                zn7Var.J0();
                return;
        }
    }
}
