package defpackage;

import android.view.View;
public final class es0 implements View.OnClickListener {
    public final byte a;
    public final os0 b;

    public es0(os0 os0Var, byte b) {
        this.a = b;
        this.b = os0Var;
    }

    @Override
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        os0 os0Var = this.b;
        switch (b) {
            case 0:
                foa foaVar = os0Var.a0;
                eeb eebVar = os0Var.a;
                if (eebVar == null) {
                    str = "";
                } else {
                    str = eebVar.E;
                }
                foaVar.a(str);
                return;
            default:
                os0Var.a0.b(os0Var.a.E);
                return;
        }
    }
}
