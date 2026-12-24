package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
public final class lc implements TextWatcher {
    public final nc a;

    public lc(nc ncVar) {
        this.a = ncVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int i;
        nc ncVar = this.a;
        TextView textView = ncVar.g2;
        if (editable != null && editable.length() != 0) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        ncVar.Y0(false);
        ncVar.Z0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
