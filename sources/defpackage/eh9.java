package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class eh9 implements TextWatcher {
    public final fh9 a;

    public eh9(fh9 fh9Var) {
        this.a = fh9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        fh9 fh9Var = this.a;
        if (fh9Var.d2 != null) {
            fh9Var.d2 = null;
            fh9Var.a2.i(sc6.M0(2131754044, null), true, true);
            ccc cccVar = fh9Var.U1;
            if (cccVar != null) {
                cccVar.O(true);
            }
        }
        fh9Var.Z0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
