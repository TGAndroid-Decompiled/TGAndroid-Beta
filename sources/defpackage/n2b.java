package defpackage;

import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class n2b implements TextWatcher {
    public boolean a;
    public int b = 2;
    public final EditTextBoldCursor c;
    public final nx7 d;
    public final long e;
    public final boolean f;
    public final d51 h;
    public final TextView n;

    public n2b(EditTextBoldCursor editTextBoldCursor, nx7 nx7Var, long j, boolean z, d51 d51Var, TextView textView) {
        this.c = editTextBoldCursor;
        this.d = nx7Var;
        this.e = j;
        this.f = z;
        this.h = d51Var;
        this.n = textView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n2b.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
