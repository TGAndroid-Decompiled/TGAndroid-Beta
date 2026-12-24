package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class g33 implements TextWatcher {
    public final qy2 a;
    public final e33 b;

    public g33(qy2 qy2Var, e33 e33Var) {
        this.a = qy2Var;
        this.b = e33Var;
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
