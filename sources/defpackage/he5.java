package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class he5 implements TextWatcher {
    public final ie5 a;

    public he5(ie5 ie5Var) {
        this.a = ie5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        ie5 ie5Var = this.a;
        le5 le5Var = ie5Var.h;
        if (ie5Var.c != 0) {
            le5Var.getConnectionsManager().cancelRequest(ie5Var.c, true);
            ie5Var.c = 0;
        }
        pf4 pf4Var = ie5Var.d;
        if (pf4Var != null) {
            gl.r(pf4Var);
        }
        ie5Var.e = null;
        if (trim.isEmpty()) {
            le5Var.g0(null);
            return;
        }
        pf4 pf4Var2 = new pf4(this, trim, (byte) 27);
        ie5Var.d = pf4Var2;
        gl.e3(pf4Var2, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
