package defpackage;

import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class g6b implements TextWatcher {
    public boolean a;
    public int b = 2;
    public final EditTextBoldCursor c;
    public final x08 d;
    public final long e;
    public final boolean f;
    public final g61 h;
    public final TextView n;

    public g6b(EditTextBoldCursor editTextBoldCursor, x08 x08Var, long j, boolean z, g61 g61Var, TextView textView) {
        this.c = editTextBoldCursor;
        this.d = x08Var;
        this.e = j;
        this.f = z;
        this.h = g61Var;
        this.n = textView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g6b.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
