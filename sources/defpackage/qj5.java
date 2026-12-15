package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class qj5 implements TextWatcher {
    public final rj5 a;

    public qj5(rj5 rj5Var) {
        this.a = rj5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        rj5 rj5Var = this.a;
        uj5 uj5Var = rj5Var.h;
        if (rj5Var.c != 0) {
            uj5Var.getConnectionsManager().cancelRequest(rj5Var.c, true);
            rj5Var.c = 0;
        }
        pj5 pj5Var = rj5Var.d;
        if (pj5Var != null) {
            bm.r(pj5Var);
        }
        rj5Var.e = null;
        if (trim.isEmpty()) {
            uj5Var.j0(null);
            return;
        }
        pj5 pj5Var2 = new pj5(this, trim, (byte) 1);
        rj5Var.d = pj5Var2;
        bm.g3(pj5Var2, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
