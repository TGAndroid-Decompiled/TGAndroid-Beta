package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class iw9 implements TextWatcher {
    public final jw9 a;

    public iw9(jw9 jw9Var) {
        this.a = jw9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        jw9 jw9Var = this.a;
        if (jw9Var.c2 != null) {
            jw9Var.c2 = null;
            jw9Var.Z1.i(xo6.M0(2131754012, null), true, true);
            suc sucVar = jw9Var.T1;
            if (sucVar != null) {
                sucVar.O(true);
            }
        }
        jw9Var.U0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
