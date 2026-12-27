package defpackage;

import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class bib implements TextWatcher {
    public boolean a;
    public int b = 2;
    public final EditTextBoldCursor c;
    public final wa8 d;
    public final long e;
    public final boolean f;
    public final z71 h;
    public final TextView n;

    public bib(EditTextBoldCursor editTextBoldCursor, wa8 wa8Var, long j, boolean z, z71 z71Var, TextView textView) {
        this.c = editTextBoldCursor;
        this.d = wa8Var;
        this.e = j;
        this.f = z;
        this.h = z71Var;
        this.n = textView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bib.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
