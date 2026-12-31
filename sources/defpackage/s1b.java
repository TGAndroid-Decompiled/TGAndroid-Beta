package defpackage;

import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class s1b implements TextWatcher {
    public boolean a;
    public int b = 2;
    public final EditTextBoldCursor c;
    public final m08 d;
    public final long e;
    public final boolean f;
    public final k61 h;
    public final TextView n;

    public s1b(EditTextBoldCursor editTextBoldCursor, m08 m08Var, long j, boolean z, k61 k61Var, TextView textView) {
        this.c = editTextBoldCursor;
        this.d = m08Var;
        this.e = j;
        this.f = z;
        this.h = k61Var;
        this.n = textView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1b.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
