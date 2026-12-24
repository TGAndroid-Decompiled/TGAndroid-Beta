package defpackage;

import android.view.View;
public final class q4b implements View.OnClickListener {
    public final byte a;
    public final v4b b;

    public q4b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                if (!v4bVar.R && v4bVar.Q) {
                    v4bVar.y(true);
                    return;
                }
                d6 d6Var = v4bVar.n0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (v4bVar.s.length() != 0) {
                    v4bVar.s.setText("");
                } else if (v4bVar.K()) {
                    while (v4bVar.K()) {
                        v4bVar.V();
                    }
                } else if (v4bVar.P()) {
                    v4bVar.u();
                }
                v4bVar.s.requestFocus();
                cn.I3(v4bVar.s);
                return;
            default:
                if (v4bVar.s.length() != 0) {
                    v4bVar.s.setText("");
                    return;
                } else if (v4bVar.P()) {
                    v4bVar.u();
                    return;
                } else {
                    v4bVar.y(true);
                    return;
                }
        }
    }
}
