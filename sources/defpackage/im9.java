package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class im9 implements TextWatcher {
    public final jm9 a;

    public im9(jm9 jm9Var) {
        this.a = jm9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        jm9 jm9Var = this.a;
        if (jm9Var.Z1 != null) {
            jm9Var.Z1 = null;
            jm9Var.W1.i(jh6.M0(2131754044, null), true, true);
            rhc rhcVar = jm9Var.Q1;
            if (rhcVar != null) {
                rhcVar.O(true);
            }
        }
        jm9Var.T0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
