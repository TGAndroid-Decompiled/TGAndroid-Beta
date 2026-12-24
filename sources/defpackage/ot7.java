package defpackage;

import android.view.View;
public final class ot7 implements View.OnClickListener {
    public final byte a;
    public final su7 b;

    public ot7(su7 su7Var, byte b) {
        this.a = b;
        this.b = su7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        su7 su7Var = this.b;
        switch (b) {
            case 0:
                su7Var.d1();
                return;
            default:
                su7Var.finishPreviewFragment();
                return;
        }
    }
}
