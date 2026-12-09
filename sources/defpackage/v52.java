package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class v52 implements TextWatcher {
    public final y52 a;

    public v52(y52 y52Var) {
        this.a = y52Var;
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
