package defpackage;

import android.view.View;
public final class qs7 implements View.OnClickListener {
    public final byte a;
    public final st7 b;

    public qs7(st7 st7Var, byte b) {
        this.a = b;
        this.b = st7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        st7 st7Var = this.b;
        switch (b) {
            case 0:
                st7Var.k1();
                return;
            default:
                st7Var.finishPreviewFragment();
                return;
        }
    }
}
