package defpackage;

import android.view.View;
public final class bva implements View.OnClickListener {
    public final byte a;
    public final gva b;

    public bva(gva gvaVar, byte b) {
        this.a = b;
        this.b = gvaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        gva gvaVar = this.b;
        switch (b) {
            case 0:
                if (!gvaVar.R && gvaVar.Q) {
                    gvaVar.y(true);
                    return;
                }
                c6 c6Var = gvaVar.n0;
                if (c6Var != null) {
                    c6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (gvaVar.s.length() != 0) {
                    gvaVar.s.setText("");
                } else if (gvaVar.L()) {
                    while (gvaVar.L()) {
                        gvaVar.X();
                    }
                } else if (gvaVar.Q()) {
                    gvaVar.v();
                }
                gvaVar.s.requestFocus();
                nm.J3(gvaVar.s);
                return;
            default:
                if (gvaVar.s.length() != 0) {
                    gvaVar.s.setText("");
                    return;
                } else if (gvaVar.Q()) {
                    gvaVar.v();
                    return;
                } else {
                    gvaVar.y(true);
                    return;
                }
        }
    }
}
