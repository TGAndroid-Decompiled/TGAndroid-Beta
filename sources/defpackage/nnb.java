package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.NumberTextView;
public final class nnb implements TextWatcher {
    public final NumberTextView a;
    public final mnb b;

    public nnb(NumberTextView numberTextView, mnb mnbVar) {
        this.a = numberTextView;
        this.b = mnbVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        this.a.a(50 - Character.codePointCount(editable, 0, editable.length()), true);
        this.b.setErrorText(null);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
