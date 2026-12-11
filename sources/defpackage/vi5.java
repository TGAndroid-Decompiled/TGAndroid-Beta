package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class vi5 implements TextWatcher {
    public final wi5 a;

    public vi5(wi5 wi5Var) {
        this.a = wi5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        wi5 wi5Var = this.a;
        zi5 zi5Var = wi5Var.h;
        if (wi5Var.c != 0) {
            zi5Var.getConnectionsManager().cancelRequest(wi5Var.c, true);
            wi5Var.c = 0;
        }
        ti5 ti5Var = wi5Var.d;
        if (ti5Var != null) {
            am.r(ti5Var);
        }
        wi5Var.e = null;
        if (trim.isEmpty()) {
            zi5Var.j0(null);
            return;
        }
        ti5 ti5Var2 = new ti5(this, trim, (byte) 2);
        wi5Var.d = ti5Var2;
        am.g3(ti5Var2, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
