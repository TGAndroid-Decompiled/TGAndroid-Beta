package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class j33 implements TextWatcher {
    public final ty2 a;
    public final h33 b;

    public j33(ty2 ty2Var, h33 h33Var) {
        this.a = ty2Var;
        this.b = h33Var;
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
