package defpackage;

import android.view.View;
public final class a08 implements View.OnClickListener {
    public final byte a;
    public final c18 b;

    public a08(c18 c18Var, byte b) {
        this.a = b;
        this.b = c18Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        c18 c18Var = this.b;
        switch (b) {
            case 0:
                c18Var.k1();
                return;
            default:
                c18Var.finishPreviewFragment();
                return;
        }
    }
}
