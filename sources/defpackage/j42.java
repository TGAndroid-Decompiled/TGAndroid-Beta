package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class j42 implements TextWatcher {
    public final m42 a;

    public j42(m42 m42Var) {
        this.a = m42Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        this.a.i0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
