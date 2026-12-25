package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class o72 implements TextWatcher {
    public final r72 a;

    public o72(r72 r72Var) {
        this.a = r72Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        this.a.x0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
