package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class o23 implements TextWatcher {
    public final zw2 a;
    public final m23 b;

    public o23(zw2 zw2Var, m23 m23Var) {
        this.a = zw2Var;
        this.b = m23Var;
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
