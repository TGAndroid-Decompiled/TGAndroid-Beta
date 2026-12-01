package defpackage;

import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r3b implements TextWatcher {
    public boolean a;
    public int b = 2;
    public final EditTextBoldCursor c;
    public final ry7 d;
    public final long e;
    public final boolean f;
    public final o51 h;
    public final TextView n;

    public r3b(EditTextBoldCursor editTextBoldCursor, ry7 ry7Var, long j, boolean z, o51 o51Var, TextView textView) {
        this.c = editTextBoldCursor;
        this.d = ry7Var;
        this.e = j;
        this.f = z;
        this.h = o51Var;
        this.n = textView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r3b.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
