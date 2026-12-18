package defpackage;

import android.view.View;
public final class u2b implements View.OnClickListener {
    public final byte a;
    public final z2b b;

    public u2b(z2b z2bVar, byte b) {
        this.a = b;
        this.b = z2bVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        z2b z2bVar = this.b;
        switch (b) {
            case 0:
                if (!z2bVar.R && z2bVar.Q) {
                    z2bVar.w(true);
                    return;
                }
                d6 d6Var = z2bVar.n0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (z2bVar.s.length() != 0) {
                    z2bVar.s.setText("");
                } else if (z2bVar.I()) {
                    while (z2bVar.I()) {
                        z2bVar.U();
                    }
                } else if (z2bVar.O()) {
                    z2bVar.t();
                }
                z2bVar.s.requestFocus();
                cm.H3(z2bVar.s);
                return;
            default:
                if (z2bVar.s.length() != 0) {
                    z2bVar.s.setText("");
                    return;
                } else if (z2bVar.O()) {
                    z2bVar.t();
                    return;
                } else {
                    z2bVar.w(true);
                    return;
                }
        }
    }
}
