package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class ll9 implements TextWatcher {
    public final ml9 a;

    public ll9(ml9 ml9Var) {
        this.a = ml9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        ml9 ml9Var = this.a;
        if (ml9Var.Z1 != null) {
            ml9Var.Z1 = null;
            ml9Var.W1.i(ag6.M0(2131754044, null), true, true);
            ahc ahcVar = ml9Var.Q1;
            if (ahcVar != null) {
                ahcVar.O(true);
            }
        }
        ml9Var.T0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
