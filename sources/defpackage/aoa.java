package defpackage;

import android.view.View;
public final class aoa implements View.OnClickListener {
    public final byte a;
    public final eoa b;

    public aoa(eoa eoaVar, byte b) {
        this.a = b;
        this.b = eoaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        eoa eoaVar = this.b;
        switch (b) {
            case 0:
                if (!eoaVar.M && eoaVar.L) {
                    eoaVar.p(true);
                    return;
                }
                d6 d6Var = eoaVar.f0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (eoaVar.s.length() != 0) {
                    eoaVar.s.setText("");
                } else if (eoaVar.D()) {
                    eoaVar.o();
                }
                eoaVar.s.requestFocus();
                hm.E3(eoaVar.s);
                return;
            default:
                if (eoaVar.s.length() != 0) {
                    eoaVar.s.setText("");
                    return;
                } else if (eoaVar.D()) {
                    eoaVar.o();
                    return;
                } else {
                    eoaVar.p(true);
                    return;
                }
        }
    }
}
