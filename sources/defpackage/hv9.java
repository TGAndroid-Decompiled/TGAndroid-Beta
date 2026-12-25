package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class hv9 implements TextWatcher {
    public final iv9 a;

    public hv9(iv9 iv9Var) {
        this.a = iv9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        iv9 iv9Var = this.a;
        if (iv9Var.c2 != null) {
            iv9Var.c2 = null;
            iv9Var.Z1.i(uo6.M0(2131754012, null), true, true);
            jtc jtcVar = iv9Var.T1;
            if (jtcVar != null) {
                jtcVar.O(true);
            }
        }
        iv9Var.U0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
