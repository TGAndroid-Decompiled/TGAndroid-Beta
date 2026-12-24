package defpackage;

import android.view.View;
public final class vu4 implements View.OnClickListener {
    public final byte a;
    public final fv4 b;

    public vu4(fv4 fv4Var, byte b) {
        this.a = b;
        this.b = fv4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        fv4 fv4Var = this.b;
        switch (b) {
            case 0:
                fv4Var.f();
                return;
            case 1:
                fv4Var.f();
                return;
            default:
                fv4Var.f();
                return;
        }
    }
}
