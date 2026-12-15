package defpackage;

import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class j8b implements TextWatcher {
    public boolean a;
    public int b = 2;
    public final EditTextBoldCursor c;
    public final t28 d;
    public final long e;
    public final boolean f;
    public final o61 h;
    public final TextView n;

    public j8b(EditTextBoldCursor editTextBoldCursor, t28 t28Var, long j, boolean z, o61 o61Var, TextView textView) {
        this.c = editTextBoldCursor;
        this.d = t28Var;
        this.e = j;
        this.f = z;
        this.h = o61Var;
        this.n = textView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j8b.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
