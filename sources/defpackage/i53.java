package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class i53 implements TextWatcher {
    public final sz2 a;
    public final g53 b;

    public i53(sz2 sz2Var, g53 g53Var) {
        this.a = sz2Var;
        this.b = g53Var;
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
