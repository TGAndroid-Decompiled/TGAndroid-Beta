package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
public final class ic implements TextWatcher {
    public final kc a;

    public ic(kc kcVar) {
        this.a = kcVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int i;
        kc kcVar = this.a;
        TextView textView = kcVar.h2;
        if (editable != null && editable.length() != 0) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        kcVar.d1(false);
        kcVar.e1();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
