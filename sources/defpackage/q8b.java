package defpackage;

import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class q8b implements TextWatcher {
    public boolean a;
    public int b = 2;
    public final EditTextBoldCursor c;
    public final b38 d;
    public final long e;
    public final boolean f;
    public final o61 h;
    public final TextView n;

    public q8b(EditTextBoldCursor editTextBoldCursor, b38 b38Var, long j, boolean z, o61 o61Var, TextView textView) {
        this.c = editTextBoldCursor;
        this.d = b38Var;
        this.e = j;
        this.f = z;
        this.h = o61Var;
        this.n = textView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q8b.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
