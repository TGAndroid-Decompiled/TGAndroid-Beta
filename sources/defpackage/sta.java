package defpackage;

import android.view.View;
public final class sta implements View.OnClickListener {
    public final byte a;
    public final xta b;

    public sta(xta xtaVar, byte b) {
        this.a = b;
        this.b = xtaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        xta xtaVar = this.b;
        switch (b) {
            case 0:
                if (!xtaVar.O && xtaVar.N) {
                    xtaVar.x(true);
                    return;
                }
                d6 d6Var = xtaVar.k0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (xtaVar.s.length() != 0) {
                    xtaVar.s.setText("");
                } else if (xtaVar.K()) {
                    while (xtaVar.K()) {
                        xtaVar.W();
                    }
                } else if (xtaVar.P()) {
                    xtaVar.u();
                }
                xtaVar.s.requestFocus();
                bm.H3(xtaVar.s);
                return;
            default:
                if (xtaVar.s.length() != 0) {
                    xtaVar.s.setText("");
                    return;
                } else if (xtaVar.P()) {
                    xtaVar.u();
                    return;
                } else {
                    xtaVar.x(true);
                    return;
                }
        }
    }
}
