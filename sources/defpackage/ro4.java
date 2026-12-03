package defpackage;

import android.view.View;
public final class ro4 implements View.OnClickListener {
    public final byte a;
    public final bp4 b;

    public ro4(bp4 bp4Var, byte b) {
        this.a = b;
        this.b = bp4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bp4 bp4Var = this.b;
        switch (b) {
            case 0:
                bp4Var.f();
                return;
            case 1:
                bp4Var.f();
                return;
            default:
                bp4Var.f();
                return;
        }
    }
}
