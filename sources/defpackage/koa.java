package defpackage;

import android.view.View;
public final class koa implements View.OnClickListener {
    public final byte a;
    public final poa b;

    public koa(poa poaVar, byte b) {
        this.a = b;
        this.b = poaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        poa poaVar = this.b;
        switch (b) {
            case 0:
                if (!poaVar.R && poaVar.Q) {
                    poaVar.y(true);
                    return;
                }
                e6 e6Var = poaVar.n0;
                if (e6Var != null) {
                    e6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (poaVar.s.length() != 0) {
                    poaVar.s.setText("");
                } else if (poaVar.K()) {
                    while (poaVar.K()) {
                        poaVar.W();
                    }
                } else if (poaVar.P()) {
                    poaVar.v();
                }
                poaVar.s.requestFocus();
                pm.J3(poaVar.s);
                return;
            default:
                if (poaVar.s.length() != 0) {
                    poaVar.s.setText("");
                    return;
                } else if (poaVar.P()) {
                    poaVar.v();
                    return;
                } else {
                    poaVar.y(true);
                    return;
                }
        }
    }
}
