package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class qp5 implements TextWatcher {
    public final rp5 a;

    public qp5(rp5 rp5Var) {
        this.a = rp5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        rp5 rp5Var = this.a;
        up5 up5Var = rp5Var.h;
        if (rp5Var.c != 0) {
            up5Var.getConnectionsManager().cancelRequest(rp5Var.c, true);
            rp5Var.c = 0;
        }
        af5 af5Var = rp5Var.d;
        if (af5Var != null) {
            cn.r(af5Var);
        }
        rp5Var.e = null;
        if (trim.isEmpty()) {
            up5Var.p0(null);
            return;
        }
        af5 af5Var2 = new af5(this, trim, (byte) 10);
        rp5Var.d = af5Var2;
        cn.h3(af5Var2, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
