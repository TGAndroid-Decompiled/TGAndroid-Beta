package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class l52 implements TextWatcher {
    public final o52 a;

    public l52(o52 o52Var) {
        this.a = o52Var;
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
