package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class q53 implements TextWatcher {
    public final a03 a;
    public final o53 b;

    public q53(a03 a03Var, o53 o53Var) {
        this.a = a03Var;
        this.b = o53Var;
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
