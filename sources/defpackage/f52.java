package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class f52 implements TextWatcher {
    public final i52 a;

    public f52(i52 i52Var) {
        this.a = i52Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        this.a.i0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
