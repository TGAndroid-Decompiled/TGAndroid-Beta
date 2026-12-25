package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class o53 implements TextWatcher {
    public final yz2 a;
    public final m53 b;

    public o53(yz2 yz2Var, m53 m53Var) {
        this.a = yz2Var;
        this.b = m53Var;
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
