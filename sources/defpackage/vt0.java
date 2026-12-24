package defpackage;

import android.view.View;
public final class vt0 implements View.OnClickListener {
    public final byte a;
    public final du0 b;

    public vt0(du0 du0Var, byte b) {
        this.a = b;
        this.b = du0Var;
    }

    @Override
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        du0 du0Var = this.b;
        switch (b) {
            case 0:
                cza czaVar = du0Var.J;
                gpb gpbVar = du0Var.a;
                if (gpbVar == null) {
                    str = "";
                } else {
                    str = gpbVar.E;
                }
                czaVar.a(str);
                return;
            default:
                du0Var.J.b(du0Var.a.E);
                return;
        }
    }
}
