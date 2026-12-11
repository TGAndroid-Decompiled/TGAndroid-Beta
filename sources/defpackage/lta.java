package defpackage;

import android.view.View;
public final class lta implements View.OnClickListener {
    public final byte a;
    public final qta b;

    public lta(qta qtaVar, byte b) {
        this.a = b;
        this.b = qtaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qta qtaVar = this.b;
        switch (b) {
            case 0:
                if (!qtaVar.O && qtaVar.N) {
                    qtaVar.x(true);
                    return;
                }
                d6 d6Var = qtaVar.k0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (qtaVar.s.length() != 0) {
                    qtaVar.s.setText("");
                } else if (qtaVar.K()) {
                    while (qtaVar.K()) {
                        qtaVar.W();
                    }
                } else if (qtaVar.P()) {
                    qtaVar.u();
                }
                qtaVar.s.requestFocus();
                am.H3(qtaVar.s);
                return;
            default:
                if (qtaVar.s.length() != 0) {
                    qtaVar.s.setText("");
                    return;
                } else if (qtaVar.P()) {
                    qtaVar.u();
                    return;
                } else {
                    qtaVar.x(true);
                    return;
                }
        }
    }
}
