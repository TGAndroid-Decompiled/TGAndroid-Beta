package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class ak5 implements TextWatcher {
    public final bk5 a;

    public ak5(bk5 bk5Var) {
        this.a = bk5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        bk5 bk5Var = this.a;
        ek5 ek5Var = bk5Var.h;
        if (bk5Var.c != 0) {
            ek5Var.getConnectionsManager().cancelRequest(bk5Var.c, true);
            bk5Var.c = 0;
        }
        va5 va5Var = bk5Var.d;
        if (va5Var != null) {
            nm.r(va5Var);
        }
        bk5Var.e = null;
        if (trim.isEmpty()) {
            ek5Var.q0(null);
            return;
        }
        va5 va5Var2 = new va5(this, trim, (byte) 10);
        bk5Var.d = va5Var2;
        nm.i3(va5Var2, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
