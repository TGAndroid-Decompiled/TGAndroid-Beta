package defpackage;

import android.view.View;
public final class rna implements View.OnClickListener {
    public final byte a;
    public final vna b;

    public rna(vna vnaVar, byte b) {
        this.a = b;
        this.b = vnaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        vna vnaVar = this.b;
        switch (b) {
            case 0:
                if (!vnaVar.M && vnaVar.L) {
                    vnaVar.o(true);
                    return;
                }
                d6 d6Var = vnaVar.f0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (vnaVar.s.length() != 0) {
                    vnaVar.s.setText("");
                } else if (vnaVar.C()) {
                    vnaVar.n();
                }
                vnaVar.s.requestFocus();
                gl.F3(vnaVar.s);
                return;
            default:
                if (vnaVar.s.length() != 0) {
                    vnaVar.s.setText("");
                    return;
                } else if (vnaVar.C()) {
                    vnaVar.n();
                    return;
                } else {
                    vnaVar.o(true);
                    return;
                }
        }
    }
}
