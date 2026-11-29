package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class cf5 implements TextWatcher {
    public final df5 a;

    public cf5(df5 df5Var) {
        this.a = df5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        df5 df5Var = this.a;
        gf5 gf5Var = df5Var.h;
        if (df5Var.c != 0) {
            gf5Var.getConnectionsManager().cancelRequest(df5Var.c, true);
            df5Var.c = 0;
        }
        vf4 vf4Var = df5Var.d;
        if (vf4Var != null) {
            hm.r(vf4Var);
        }
        df5Var.e = null;
        if (trim.isEmpty()) {
            gf5Var.i0(null);
            return;
        }
        vf4 vf4Var2 = new vf4(this, trim, (byte) 28);
        df5Var.d = vf4Var2;
        hm.d3(vf4Var2, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
