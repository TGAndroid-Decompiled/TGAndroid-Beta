package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class qu9 implements TextWatcher {
    public final ru9 a;

    public qu9(ru9 ru9Var) {
        this.a = ru9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        ru9 ru9Var = this.a;
        if (ru9Var.c2 != null) {
            ru9Var.c2 = null;
            ru9Var.Z1.i(on6.M0(2131754044, null), true, true);
            ksc kscVar = ru9Var.T1;
            if (kscVar != null) {
                kscVar.O(true);
            }
        }
        ru9Var.T0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
