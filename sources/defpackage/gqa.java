package defpackage;

import android.view.View;
public final class gqa implements View.OnClickListener {
    public final byte a;
    public final lqa b;

    public gqa(lqa lqaVar, byte b) {
        this.a = b;
        this.b = lqaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        lqa lqaVar = this.b;
        switch (b) {
            case 0:
                if (!lqaVar.O && lqaVar.N) {
                    lqaVar.x(true);
                    return;
                }
                d6 d6Var = lqaVar.k0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (lqaVar.s.length() != 0) {
                    lqaVar.s.setText("");
                } else if (lqaVar.L()) {
                    while (lqaVar.L()) {
                        lqaVar.W();
                    }
                } else if (lqaVar.Q()) {
                    lqaVar.t();
                }
                lqaVar.s.requestFocus();
                gl.F3(lqaVar.s);
                return;
            default:
                if (lqaVar.s.length() != 0) {
                    lqaVar.s.setText("");
                    return;
                } else if (lqaVar.Q()) {
                    lqaVar.t();
                    return;
                } else {
                    lqaVar.x(true);
                    return;
                }
        }
    }
}
