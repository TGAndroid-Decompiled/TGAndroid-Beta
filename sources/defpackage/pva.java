package defpackage;

import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class pva implements TextWatcher {
    public boolean a;
    public final int b;
    public final EditTextBoldCursor c;
    public final ry7 d;
    public final int[] e;
    public final TextView f;

    public pva(int i, EditTextBoldCursor editTextBoldCursor, ry7 ry7Var, int[] iArr, TextView textView) {
        this.b = i;
        this.c = editTextBoldCursor;
        this.d = ry7Var;
        this.e = iArr;
        this.f = textView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pva.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
