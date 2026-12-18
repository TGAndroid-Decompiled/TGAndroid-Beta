package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class no5 implements TextWatcher {
    public final oo5 a;

    public no5(oo5 oo5Var) {
        this.a = oo5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        oo5 oo5Var = this.a;
        ro5 ro5Var = oo5Var.h;
        if (oo5Var.c != 0) {
            ro5Var.getConnectionsManager().cancelRequest(oo5Var.c, true);
            oo5Var.c = 0;
        }
        dg5 dg5Var = oo5Var.d;
        if (dg5Var != null) {
            cm.r(dg5Var);
        }
        oo5Var.e = null;
        if (trim.isEmpty()) {
            ro5Var.p0(null);
            return;
        }
        dg5 dg5Var2 = new dg5(this, trim, (byte) 8);
        oo5Var.d = dg5Var2;
        cm.g3(dg5Var2, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
