package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class s23 implements TextWatcher {
    public final dx2 a;
    public final q23 b;

    public s23(dx2 dx2Var, q23 q23Var) {
        this.a = dx2Var;
        this.b = q23Var;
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
