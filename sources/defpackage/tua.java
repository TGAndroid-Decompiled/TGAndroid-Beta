package defpackage;

import android.view.View;
public final class tua implements View.OnClickListener {
    public final byte a;
    public final yua b;

    public tua(yua yuaVar, byte b) {
        this.a = b;
        this.b = yuaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        yua yuaVar = this.b;
        switch (b) {
            case 0:
                if (!yuaVar.O && yuaVar.N) {
                    yuaVar.x(true);
                    return;
                }
                d6 d6Var = yuaVar.k0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (yuaVar.s.length() != 0) {
                    yuaVar.s.setText("");
                } else if (yuaVar.K()) {
                    while (yuaVar.K()) {
                        yuaVar.V();
                    }
                } else if (yuaVar.P()) {
                    yuaVar.t();
                }
                yuaVar.s.requestFocus();
                bm.H3(yuaVar.s);
                return;
            default:
                if (yuaVar.s.length() != 0) {
                    yuaVar.s.setText("");
                    return;
                } else if (yuaVar.P()) {
                    yuaVar.t();
                    return;
                } else {
                    yuaVar.x(true);
                    return;
                }
        }
    }
}
