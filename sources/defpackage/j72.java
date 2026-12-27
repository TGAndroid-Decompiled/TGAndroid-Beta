package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class j72 implements TextWatcher {
    public final m72 a;

    public j72(m72 m72Var) {
        this.a = m72Var;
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
