package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class o43 implements TextWatcher {
    public final xy2 a;
    public final m43 b;

    public o43(xy2 xy2Var, m43 m43Var) {
        this.a = xy2Var;
        this.b = m43Var;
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
