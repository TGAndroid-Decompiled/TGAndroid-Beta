package defpackage;

import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class k4b implements TextWatcher {
    public boolean a;
    public int b = 2;
    public final EditTextBoldCursor c;
    public final hz7 d;
    public final long e;
    public final boolean f;
    public final a61 h;
    public final TextView n;

    public k4b(EditTextBoldCursor editTextBoldCursor, hz7 hz7Var, long j, boolean z, a61 a61Var, TextView textView) {
        this.c = editTextBoldCursor;
        this.d = hz7Var;
        this.e = j;
        this.f = z;
        this.h = a61Var;
        this.n = textView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k4b.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
