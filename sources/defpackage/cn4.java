package defpackage;

import android.view.View;
public final class cn4 implements View.OnClickListener {
    public final byte a;
    public final mn4 b;

    public cn4(mn4 mn4Var, byte b) {
        this.a = b;
        this.b = mn4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        mn4 mn4Var = this.b;
        switch (b) {
            case 0:
                mn4Var.f();
                return;
            case 1:
                mn4Var.f();
                return;
            default:
                mn4Var.f();
                return;
        }
    }
}
