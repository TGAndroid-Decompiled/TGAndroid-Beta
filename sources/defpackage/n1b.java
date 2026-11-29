package defpackage;

import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class n1b implements TextWatcher {
    public boolean a;
    public int b = 2;
    public final EditTextBoldCursor c;
    public final qw7 d;
    public final long e;
    public final boolean f;
    public final c61 h;
    public final TextView n;

    public n1b(EditTextBoldCursor editTextBoldCursor, qw7 qw7Var, long j, boolean z, c61 c61Var, TextView textView) {
        this.c = editTextBoldCursor;
        this.d = qw7Var;
        this.e = j;
        this.f = z;
        this.h = c61Var;
        this.n = textView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n1b.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
