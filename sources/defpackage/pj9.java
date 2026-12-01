package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class pj9 implements TextWatcher {
    public final qj9 a;

    public pj9(qj9 qj9Var) {
        this.a = qj9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        qj9 qj9Var = this.a;
        if (qj9Var.Z1 != null) {
            qj9Var.Z1 = null;
            qj9Var.W1.i(ue6.M0(2131754044, null), true, true);
            qec qecVar = qj9Var.Q1;
            if (qecVar != null) {
                qecVar.O(true);
            }
        }
        qj9Var.T0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
