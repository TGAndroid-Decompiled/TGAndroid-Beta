package defpackage;

import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class jgb implements TextWatcher {
    public boolean a;
    public int b = 2;
    public final EditTextBoldCursor c;
    public final l98 d;
    public final long e;
    public final boolean f;
    public final f71 h;
    public final TextView n;

    public jgb(EditTextBoldCursor editTextBoldCursor, l98 l98Var, long j, boolean z, f71 f71Var, TextView textView) {
        this.c = editTextBoldCursor;
        this.d = l98Var;
        this.e = j;
        this.f = z;
        this.h = f71Var;
        this.n = textView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jgb.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
