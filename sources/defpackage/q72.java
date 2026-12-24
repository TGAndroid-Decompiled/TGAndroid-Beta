package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class q72 implements TextWatcher {
    public final t72 a;

    public q72(t72 t72Var) {
        this.a = t72Var;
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
