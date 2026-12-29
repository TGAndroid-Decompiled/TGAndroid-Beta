package defpackage;

import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class p8b implements TextWatcher {
    public boolean a;
    public int b = 2;
    public final EditTextBoldCursor c;
    public final w48 d;
    public final long e;
    public final boolean f;
    public final w61 h;
    public final TextView n;

    public p8b(EditTextBoldCursor editTextBoldCursor, w48 w48Var, long j, boolean z, w61 w61Var, TextView textView) {
        this.c = editTextBoldCursor;
        this.d = w48Var;
        this.e = j;
        this.f = z;
        this.h = w61Var;
        this.n = textView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p8b.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
