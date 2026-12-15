package defpackage;

import android.view.View;
public final class fs0 implements View.OnClickListener {
    public final byte a;
    public final ps0 b;

    public fs0(ps0 ps0Var, byte b) {
        this.a = b;
        this.b = ps0Var;
    }

    @Override
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        ps0 ps0Var = this.b;
        switch (b) {
            case 0:
                npa npaVar = ps0Var.a0;
                rfb rfbVar = ps0Var.a;
                if (rfbVar == null) {
                    str = "";
                } else {
                    str = rfbVar.E;
                }
                npaVar.a(str);
                return;
            default:
                ps0Var.a0.b(ps0Var.a.E);
                return;
        }
    }
}
