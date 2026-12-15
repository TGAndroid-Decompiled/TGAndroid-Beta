package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class sj5 implements TextWatcher {
    public final tj5 a;

    public sj5(tj5 tj5Var) {
        this.a = tj5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        tj5 tj5Var = this.a;
        wj5 wj5Var = tj5Var.h;
        if (tj5Var.c != 0) {
            wj5Var.getConnectionsManager().cancelRequest(tj5Var.c, true);
            tj5Var.c = 0;
        }
        rj5 rj5Var = tj5Var.d;
        if (rj5Var != null) {
            bm.r(rj5Var);
        }
        tj5Var.e = null;
        if (trim.isEmpty()) {
            wj5Var.j0(null);
            return;
        }
        rj5 rj5Var2 = new rj5(this, trim, (byte) 1);
        tj5Var.d = rj5Var2;
        bm.g3(rj5Var2, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
