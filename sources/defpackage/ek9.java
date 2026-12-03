package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class ek9 implements TextWatcher {
    public final fk9 a;

    public ek9(fk9 fk9Var) {
        this.a = fk9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        fk9 fk9Var = this.a;
        if (fk9Var.Z1 != null) {
            fk9Var.Z1 = null;
            fk9Var.W1.i(of6.M0(2131754044, null), true, true);
            kfc kfcVar = fk9Var.Q1;
            if (kfcVar != null) {
                kfcVar.O(true);
            }
        }
        fk9Var.T0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
