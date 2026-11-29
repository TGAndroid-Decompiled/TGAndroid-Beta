package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class nh9 implements TextWatcher {
    public final oh9 a;

    public nh9(oh9 oh9Var) {
        this.a = oh9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        oh9 oh9Var = this.a;
        if (oh9Var.d2 != null) {
            oh9Var.d2 = null;
            oh9Var.a2.i(nd6.M0(2131754020, null), true, true);
            ncc nccVar = oh9Var.U1;
            if (nccVar != null) {
                nccVar.O(true);
            }
        }
        oh9Var.Z0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
