package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class qn9 implements TextWatcher {
    public final rn9 a;

    public qn9(rn9 rn9Var) {
        this.a = rn9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        rn9 rn9Var = this.a;
        if (rn9Var.Z1 != null) {
            rn9Var.Z1 = null;
            rn9Var.W1.i(ii6.M0(2131754044, null), true, true);
            tjc tjcVar = rn9Var.Q1;
            if (tjcVar != null) {
                tjcVar.O(true);
            }
        }
        rn9Var.T0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
