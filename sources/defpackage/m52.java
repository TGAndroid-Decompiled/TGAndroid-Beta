package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class m52 implements TextWatcher {
    public final p52 a;

    public m52(p52 p52Var) {
        this.a = p52Var;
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
