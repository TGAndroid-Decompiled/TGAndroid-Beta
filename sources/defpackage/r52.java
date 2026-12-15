package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class r52 implements TextWatcher {
    public final u52 a;

    public r52(u52 u52Var) {
        this.a = u52Var;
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
