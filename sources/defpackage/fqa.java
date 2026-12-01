package defpackage;

import android.view.View;
public final class fqa implements View.OnClickListener {
    public final byte a;
    public final kqa b;

    public fqa(kqa kqaVar, byte b) {
        this.a = b;
        this.b = kqaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        kqa kqaVar = this.b;
        switch (b) {
            case 0:
                if (!kqaVar.O && kqaVar.N) {
                    kqaVar.x(true);
                    return;
                }
                d6 d6Var = kqaVar.k0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (kqaVar.s.length() != 0) {
                    kqaVar.s.setText("");
                } else if (kqaVar.L()) {
                    while (kqaVar.L()) {
                        kqaVar.W();
                    }
                } else if (kqaVar.Q()) {
                    kqaVar.t();
                }
                kqaVar.s.requestFocus();
                gl.F3(kqaVar.s);
                return;
            default:
                if (kqaVar.s.length() != 0) {
                    kqaVar.s.setText("");
                    return;
                } else if (kqaVar.Q()) {
                    kqaVar.t();
                    return;
                } else {
                    kqaVar.x(true);
                    return;
                }
        }
    }
}
