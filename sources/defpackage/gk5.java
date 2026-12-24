package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class gk5 implements TextWatcher {
    public final hk5 a;

    public gk5(hk5 hk5Var) {
        this.a = hk5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        hk5 hk5Var = this.a;
        kk5 kk5Var = hk5Var.h;
        if (hk5Var.c != 0) {
            kk5Var.getConnectionsManager().cancelRequest(hk5Var.c, true);
            hk5Var.c = 0;
        }
        ek5 ek5Var = hk5Var.d;
        if (ek5Var != null) {
            bm.r(ek5Var);
        }
        hk5Var.e = null;
        if (trim.isEmpty()) {
            kk5Var.i0(null);
            return;
        }
        ek5 ek5Var2 = new ek5(this, trim, (byte) 2);
        hk5Var.d = ek5Var2;
        bm.h3(ek5Var2, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
