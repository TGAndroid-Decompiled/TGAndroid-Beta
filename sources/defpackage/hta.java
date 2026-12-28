package defpackage;

import android.view.View;
public final class hta implements View.OnClickListener {
    public final byte a;
    public final mta b;

    public hta(mta mtaVar, byte b) {
        this.a = b;
        this.b = mtaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        mta mtaVar = this.b;
        switch (b) {
            case 0:
                if (!mtaVar.R && mtaVar.Q) {
                    mtaVar.y(true);
                    return;
                }
                c6 c6Var = mtaVar.n0;
                if (c6Var != null) {
                    c6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (mtaVar.s.length() != 0) {
                    mtaVar.s.setText("");
                } else if (mtaVar.L()) {
                    while (mtaVar.L()) {
                        mtaVar.W();
                    }
                } else if (mtaVar.Q()) {
                    mtaVar.v();
                }
                mtaVar.s.requestFocus();
                nm.J3(mtaVar.s);
                return;
            default:
                if (mtaVar.s.length() != 0) {
                    mtaVar.s.setText("");
                    return;
                } else if (mtaVar.Q()) {
                    mtaVar.v();
                    return;
                } else {
                    mtaVar.y(true);
                    return;
                }
        }
    }
}
