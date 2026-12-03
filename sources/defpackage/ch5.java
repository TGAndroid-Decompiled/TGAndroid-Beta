package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class ch5 implements TextWatcher {
    public final dh5 a;

    public ch5(dh5 dh5Var) {
        this.a = dh5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        dh5 dh5Var = this.a;
        gh5 gh5Var = dh5Var.h;
        if (dh5Var.c != 0) {
            gh5Var.getConnectionsManager().cancelRequest(dh5Var.c, true);
            dh5Var.c = 0;
        }
        ii4 ii4Var = dh5Var.d;
        if (ii4Var != null) {
            ol.r(ii4Var);
        }
        dh5Var.e = null;
        if (trim.isEmpty()) {
            gh5Var.i0(null);
            return;
        }
        ii4 ii4Var2 = new ii4(this, trim, (byte) 27);
        dh5Var.d = ii4Var2;
        ol.e3(ii4Var2, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
