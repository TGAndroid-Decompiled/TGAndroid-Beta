package defpackage;

import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class b7b implements TextWatcher {
    public boolean a;
    public int b = 2;
    public final EditTextBoldCursor c;
    public final c28 d;
    public final long e;
    public final boolean f;
    public final l61 h;
    public final TextView n;

    public b7b(EditTextBoldCursor editTextBoldCursor, c28 c28Var, long j, boolean z, l61 l61Var, TextView textView) {
        this.c = editTextBoldCursor;
        this.d = c28Var;
        this.e = j;
        this.f = z;
        this.h = l61Var;
        this.n = textView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b7b.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
