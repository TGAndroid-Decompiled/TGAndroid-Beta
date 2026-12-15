package defpackage;

import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class n8b implements TextWatcher {
    public boolean a;
    public int b = 2;
    public final EditTextBoldCursor c;
    public final y28 d;
    public final long e;
    public final boolean f;
    public final o61 h;
    public final TextView n;

    public n8b(EditTextBoldCursor editTextBoldCursor, y28 y28Var, long j, boolean z, o61 o61Var, TextView textView) {
        this.c = editTextBoldCursor;
        this.d = y28Var;
        this.e = j;
        this.f = z;
        this.h = o61Var;
        this.n = textView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n8b.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
