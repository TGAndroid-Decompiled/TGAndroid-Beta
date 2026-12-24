package defpackage;

import android.view.View;
public final class ds0 implements View.OnClickListener {
    public final byte a;
    public final ls0 b;

    public ds0(ls0 ls0Var, byte b) {
        this.a = b;
        this.b = ls0Var;
    }

    @Override
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        ls0 ls0Var = this.b;
        switch (b) {
            case 0:
                lra lraVar = ls0Var.G;
                lhb lhbVar = ls0Var.a;
                if (lhbVar == null) {
                    str = "";
                } else {
                    str = lhbVar.E;
                }
                lraVar.a(str);
                return;
            default:
                ls0Var.G.b(ls0Var.a.E);
                return;
        }
    }
}
