package defpackage;

import android.view.View;
public final class vqa implements View.OnClickListener {
    public final byte a;
    public final ara b;

    public vqa(ara araVar, byte b) {
        this.a = b;
        this.b = araVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ara araVar = this.b;
        switch (b) {
            case 0:
                if (!araVar.O && araVar.N) {
                    araVar.w(true);
                    return;
                }
                d6 d6Var = araVar.k0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (araVar.s.length() != 0) {
                    araVar.s.setText("");
                } else if (araVar.L()) {
                    while (araVar.L()) {
                        araVar.W();
                    }
                } else if (araVar.Q()) {
                    araVar.t();
                }
                araVar.s.requestFocus();
                ol.F3(araVar.s);
                return;
            default:
                if (araVar.s.length() != 0) {
                    araVar.s.setText("");
                    return;
                } else if (araVar.Q()) {
                    araVar.t();
                    return;
                } else {
                    araVar.w(true);
                    return;
                }
        }
    }
}
