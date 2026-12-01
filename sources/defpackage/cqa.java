package defpackage;

import android.view.View;
public final class cqa implements View.OnClickListener {
    public final byte a;
    public final hqa b;

    public cqa(hqa hqaVar, byte b) {
        this.a = b;
        this.b = hqaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        hqa hqaVar = this.b;
        switch (b) {
            case 0:
                if (!hqaVar.O && hqaVar.N) {
                    hqaVar.x(true);
                    return;
                }
                d6 d6Var = hqaVar.k0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (hqaVar.s.length() != 0) {
                    hqaVar.s.setText("");
                } else if (hqaVar.L()) {
                    while (hqaVar.L()) {
                        hqaVar.W();
                    }
                } else if (hqaVar.Q()) {
                    hqaVar.t();
                }
                hqaVar.s.requestFocus();
                gl.F3(hqaVar.s);
                return;
            default:
                if (hqaVar.s.length() != 0) {
                    hqaVar.s.setText("");
                    return;
                } else if (hqaVar.Q()) {
                    hqaVar.t();
                    return;
                } else {
                    hqaVar.x(true);
                    return;
                }
        }
    }
}
