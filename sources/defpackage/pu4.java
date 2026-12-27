package defpackage;

import android.view.View;
public final class pu4 implements View.OnClickListener {
    public final byte a;
    public final zu4 b;

    public pu4(zu4 zu4Var, byte b) {
        this.a = b;
        this.b = zu4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zu4 zu4Var = this.b;
        switch (b) {
            case 0:
                zu4Var.f();
                return;
            case 1:
                zu4Var.f();
                return;
            default:
                zu4Var.f();
                return;
        }
    }
}
