package defpackage;

import android.view.View;
public final class q3b implements View.OnClickListener {
    public final byte a;
    public final v3b b;

    public q3b(v3b v3bVar, byte b) {
        this.a = b;
        this.b = v3bVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        v3b v3bVar = this.b;
        switch (b) {
            case 0:
                if (!v3bVar.R && v3bVar.Q) {
                    v3bVar.z(true);
                    return;
                }
                d6 d6Var = v3bVar.n0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (v3bVar.s.length() != 0) {
                    v3bVar.s.setText("");
                } else if (v3bVar.L()) {
                    while (v3bVar.L()) {
                        v3bVar.W();
                    }
                } else if (v3bVar.Q()) {
                    v3bVar.v();
                }
                v3bVar.s.requestFocus();
                cn.I3(v3bVar.s);
                return;
            default:
                if (v3bVar.s.length() != 0) {
                    v3bVar.s.setText("");
                    return;
                } else if (v3bVar.Q()) {
                    v3bVar.v();
                    return;
                } else {
                    v3bVar.z(true);
                    return;
                }
        }
    }
}
