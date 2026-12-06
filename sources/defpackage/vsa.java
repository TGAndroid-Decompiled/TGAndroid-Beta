package defpackage;

import android.view.View;
public final class vsa implements View.OnClickListener {
    public final byte a;
    public final ata b;

    public vsa(ata ataVar, byte b) {
        this.a = b;
        this.b = ataVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ata ataVar = this.b;
        switch (b) {
            case 0:
                if (!ataVar.O && ataVar.N) {
                    ataVar.x(true);
                    return;
                }
                d6 d6Var = ataVar.k0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (ataVar.s.length() != 0) {
                    ataVar.s.setText("");
                } else if (ataVar.K()) {
                    while (ataVar.K()) {
                        ataVar.W();
                    }
                } else if (ataVar.P()) {
                    ataVar.u();
                }
                ataVar.s.requestFocus();
                ul.G3(ataVar.s);
                return;
            default:
                if (ataVar.s.length() != 0) {
                    ataVar.s.setText("");
                    return;
                } else if (ataVar.P()) {
                    ataVar.u();
                    return;
                } else {
                    ataVar.x(true);
                    return;
                }
        }
    }
}
