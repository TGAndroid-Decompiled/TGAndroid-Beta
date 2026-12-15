package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class pn9 implements TextWatcher {
    public final qn9 a;

    public pn9(qn9 qn9Var) {
        this.a = qn9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        qn9 qn9Var = this.a;
        if (qn9Var.Z1 != null) {
            qn9Var.Z1 = null;
            qn9Var.W1.i(hi6.M0(2131754044, null), true, true);
            rjc rjcVar = qn9Var.Q1;
            if (rjcVar != null) {
                rjcVar.O(true);
            }
        }
        qn9Var.T0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
