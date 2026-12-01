package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class mj9 implements TextWatcher {
    public final nj9 a;

    public mj9(nj9 nj9Var) {
        this.a = nj9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        nj9 nj9Var = this.a;
        if (nj9Var.Z1 != null) {
            nj9Var.Z1 = null;
            nj9Var.W1.i(ue6.M0(2131754044, null), true, true);
            lec lecVar = nj9Var.Q1;
            if (lecVar != null) {
                lecVar.O(true);
            }
        }
        nj9Var.T0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
