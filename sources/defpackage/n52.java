package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class n52 implements TextWatcher {
    public final q52 a;

    public n52(q52 q52Var) {
        this.a = q52Var;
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
