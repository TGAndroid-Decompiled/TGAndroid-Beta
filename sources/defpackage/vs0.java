package defpackage;

import android.view.View;
public final class vs0 implements View.OnClickListener {
    public final byte a;
    public final dt0 b;

    public vs0(dt0 dt0Var, byte b) {
        this.a = b;
        this.b = dt0Var;
    }

    @Override
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        dt0 dt0Var = this.b;
        switch (b) {
            case 0:
                lxa lxaVar = dt0Var.J;
                inb inbVar = dt0Var.a;
                if (inbVar == null) {
                    str = "";
                } else {
                    str = inbVar.E;
                }
                lxaVar.a(str);
                return;
            default:
                dt0Var.J.b(dt0Var.a.E);
                return;
        }
    }
}
