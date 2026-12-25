package defpackage;

import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ihb implements TextWatcher {
    public boolean a;
    public int b = 2;
    public final EditTextBoldCursor c;
    public final da8 d;
    public final long e;
    public final boolean f;
    public final d81 h;
    public final TextView n;

    public ihb(EditTextBoldCursor editTextBoldCursor, da8 da8Var, long j, boolean z, d81 d81Var, TextView textView) {
        this.c = editTextBoldCursor;
        this.d = da8Var;
        this.e = j;
        this.f = z;
        this.h = d81Var;
        this.n = textView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ihb.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
