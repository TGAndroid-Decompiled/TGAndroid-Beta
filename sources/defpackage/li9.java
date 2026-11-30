package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class li9 implements TextWatcher {
    public final mi9 a;

    public li9(mi9 mi9Var) {
        this.a = mi9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        mi9 mi9Var = this.a;
        if (mi9Var.d2 != null) {
            mi9Var.d2 = null;
            mi9Var.a2.i(xd6.M0(2131754044, null), true, true);
            jdc jdcVar = mi9Var.U1;
            if (jdcVar != null) {
                jdcVar.O(true);
            }
        }
        mi9Var.Z0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
