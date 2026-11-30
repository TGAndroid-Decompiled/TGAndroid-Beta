package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class a13 implements TextWatcher {
    public final kv2 a;
    public final y03 b;

    public a13(kv2 kv2Var, y03 y03Var) {
        this.a = kv2Var;
        this.b = y03Var;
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
