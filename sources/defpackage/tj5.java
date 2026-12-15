package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class tj5 implements TextWatcher {
    public final uj5 a;

    public tj5(uj5 uj5Var) {
        this.a = uj5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        uj5 uj5Var = this.a;
        xj5 xj5Var = uj5Var.h;
        if (uj5Var.c != 0) {
            xj5Var.getConnectionsManager().cancelRequest(uj5Var.c, true);
            uj5Var.c = 0;
        }
        sj5 sj5Var = uj5Var.d;
        if (sj5Var != null) {
            bm.r(sj5Var);
        }
        uj5Var.e = null;
        if (trim.isEmpty()) {
            xj5Var.j0(null);
            return;
        }
        sj5 sj5Var2 = new sj5(this, trim, (byte) 1);
        uj5Var.d = sj5Var2;
        bm.g3(sj5Var2, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
