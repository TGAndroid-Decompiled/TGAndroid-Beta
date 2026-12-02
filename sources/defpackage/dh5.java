package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class dh5 implements TextWatcher {
    public final eh5 a;

    public dh5(eh5 eh5Var) {
        this.a = eh5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        eh5 eh5Var = this.a;
        hh5 hh5Var = eh5Var.h;
        if (eh5Var.c != 0) {
            hh5Var.getConnectionsManager().cancelRequest(eh5Var.c, true);
            eh5Var.c = 0;
        }
        ji4 ji4Var = eh5Var.d;
        if (ji4Var != null) {
            ol.r(ji4Var);
        }
        eh5Var.e = null;
        if (trim.isEmpty()) {
            hh5Var.i0(null);
            return;
        }
        ji4 ji4Var2 = new ji4(this, trim, (byte) 27);
        eh5Var.d = ji4Var2;
        ol.e3(ji4Var2, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
