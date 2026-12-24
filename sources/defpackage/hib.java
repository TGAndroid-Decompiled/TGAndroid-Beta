package defpackage;

import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hib implements TextWatcher {
    public boolean a;
    public int b = 2;
    public final EditTextBoldCursor c;
    public final ab8 d;
    public final long e;
    public final boolean f;
    public final f81 h;
    public final TextView n;

    public hib(EditTextBoldCursor editTextBoldCursor, ab8 ab8Var, long j, boolean z, f81 f81Var, TextView textView) {
        this.c = editTextBoldCursor;
        this.d = ab8Var;
        this.e = j;
        this.f = z;
        this.h = f81Var;
        this.n = textView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hib.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
