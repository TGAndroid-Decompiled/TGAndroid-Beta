package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class t62 implements TextWatcher {
    public final w62 a;

    public t62(w62 w62Var) {
        this.a = w62Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        this.a.w0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
