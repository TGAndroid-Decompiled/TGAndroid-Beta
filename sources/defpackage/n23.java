package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class n23 implements TextWatcher {
    public final yw2 a;
    public final l23 b;

    public n23(yw2 yw2Var, l23 l23Var) {
        this.a = yw2Var;
        this.b = l23Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        this.a.run();
        this.b.run();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
