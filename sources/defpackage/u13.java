package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class u13 implements TextWatcher {
    public final fw2 a;
    public final s13 b;

    public u13(fw2 fw2Var, s13 s13Var) {
        this.a = fw2Var;
        this.b = s13Var;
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
