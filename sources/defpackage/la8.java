package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import java.io.Serializable;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class la8 implements TextWatcher {
    public final byte a = 0;
    public final EditTextBoldCursor b;
    public final Serializable c;
    public final Object d;
    public final tw7 e;

    public la8(ngb ngbVar, int[] iArr, TextView textView, EditTextBoldCursor editTextBoldCursor) {
        this.e = ngbVar;
        this.c = iArr;
        this.d = textView;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        switch (this.a) {
            case 0:
                jb8 jb8Var = (jb8) this.e;
                String str = (String) this.c;
                if (((HashMap) this.d) == jb8Var.u1) {
                    z = true;
                } else {
                    z = false;
                }
                EditTextBoldCursor editTextBoldCursor = this.b;
                jb8Var.Q0(editTextBoldCursor, str, editable, z);
                int intValue = ((Integer) editTextBoldCursor.getTag()).intValue();
                EditTextBoldCursor editTextBoldCursor2 = jb8Var.Z[intValue];
                if (intValue == 6) {
                    jb8Var.S0(true);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                return;
            default:
                if (((int[]) this.c)[0] == 2) {
                    ((ngb) this.e).A0((TextView) this.d, this.b.getText().toString(), false);
                    return;
                }
                return;
        }
    }

    public la8(jb8 jb8Var, EditTextBoldCursor editTextBoldCursor, String str, HashMap hashMap) {
        this.e = jb8Var;
        this.b = editTextBoldCursor;
        this.c = str;
        this.d = hashMap;
    }

    private final void a(Editable editable) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
