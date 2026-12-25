package defpackage;

import android.view.View;
public final class ut0 implements View.OnClickListener {
    public final byte a;
    public final cu0 b;

    public ut0(cu0 cu0Var, byte b) {
        this.a = b;
        this.b = cu0Var;
    }

    @Override
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        cu0 cu0Var = this.b;
        switch (b) {
            case 0:
                cya cyaVar = cu0Var.J;
                hob hobVar = cu0Var.a;
                if (hobVar == null) {
                    str = "";
                } else {
                    str = hobVar.E;
                }
                cyaVar.a(str);
                return;
            default:
                cu0Var.J.b(cu0Var.a.E);
                return;
        }
    }
}
