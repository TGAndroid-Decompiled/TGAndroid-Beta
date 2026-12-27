package defpackage;

import android.view.View;
public final class i4b implements View.OnClickListener {
    public final byte a;
    public final n4b b;

    public i4b(n4b n4bVar, byte b) {
        this.a = b;
        this.b = n4bVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        n4b n4bVar = this.b;
        switch (b) {
            case 0:
                if (!n4bVar.R && n4bVar.Q) {
                    n4bVar.y(true);
                    return;
                }
                d6 d6Var = n4bVar.n0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (n4bVar.s.length() != 0) {
                    n4bVar.s.setText("");
                } else if (n4bVar.K()) {
                    while (n4bVar.K()) {
                        n4bVar.W();
                    }
                } else if (n4bVar.Q()) {
                    n4bVar.v();
                }
                n4bVar.s.requestFocus();
                an.J3(n4bVar.s);
                return;
            default:
                if (n4bVar.s.length() != 0) {
                    n4bVar.s.setText("");
                    return;
                } else if (n4bVar.Q()) {
                    n4bVar.v();
                    return;
                } else {
                    n4bVar.y(true);
                    return;
                }
        }
    }
}
