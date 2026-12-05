package defpackage;

import android.view.View;
public final class isa implements View.OnClickListener {
    public final byte a;
    public final nsa b;

    public isa(nsa nsaVar, byte b) {
        this.a = b;
        this.b = nsaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        nsa nsaVar = this.b;
        switch (b) {
            case 0:
                if (!nsaVar.O && nsaVar.N) {
                    nsaVar.w(true);
                    return;
                }
                d6 d6Var = nsaVar.k0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (nsaVar.s.length() != 0) {
                    nsaVar.s.setText("");
                } else if (nsaVar.K()) {
                    while (nsaVar.K()) {
                        nsaVar.V();
                    }
                } else if (nsaVar.P()) {
                    nsaVar.t();
                }
                nsaVar.s.requestFocus();
                pl.G3(nsaVar.s);
                return;
            default:
                if (nsaVar.s.length() != 0) {
                    nsaVar.s.setText("");
                    return;
                } else if (nsaVar.P()) {
                    nsaVar.t();
                    return;
                } else {
                    nsaVar.w(true);
                    return;
                }
        }
    }
}
