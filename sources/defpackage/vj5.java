package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class vj5 implements TextWatcher {
    public final wj5 a;

    public vj5(wj5 wj5Var) {
        this.a = wj5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        wj5 wj5Var = this.a;
        zj5 zj5Var = wj5Var.h;
        if (wj5Var.c != 0) {
            zj5Var.getConnectionsManager().cancelRequest(wj5Var.c, true);
            wj5Var.c = 0;
        }
        uj5 uj5Var = wj5Var.d;
        if (uj5Var != null) {
            bm.r(uj5Var);
        }
        wj5Var.e = null;
        if (trim.isEmpty()) {
            zj5Var.j0(null);
            return;
        }
        uj5 uj5Var2 = new uj5(this, trim, (byte) 1);
        wj5Var.d = uj5Var2;
        bm.g3(uj5Var2, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
