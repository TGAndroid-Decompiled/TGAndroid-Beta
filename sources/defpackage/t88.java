package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import java.io.Serializable;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class t88 implements TextWatcher {
    public final byte a = 1;
    public final EditTextBoldCursor b;
    public final Serializable c;
    public final Object d;
    public final ov7 e;

    public t88(qeb qebVar, int[] iArr, TextView textView, EditTextBoldCursor editTextBoldCursor) {
        this.e = qebVar;
        this.c = iArr;
        this.d = textView;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        switch (this.a) {
            case 0:
                s98 s98Var = (s98) this.e;
                String str = (String) this.c;
                if (((HashMap) this.d) == s98Var.u1) {
                    z = true;
                } else {
                    z = false;
                }
                EditTextBoldCursor editTextBoldCursor = this.b;
                s98Var.Q0(editTextBoldCursor, str, editable, z);
                int intValue = ((Integer) editTextBoldCursor.getTag()).intValue();
                EditTextBoldCursor editTextBoldCursor2 = s98Var.Z[intValue];
                if (intValue == 6) {
                    s98Var.S0(true);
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
                    ((qeb) this.e).z0((TextView) this.d, this.b.getText().toString(), false);
                    return;
                }
                return;
        }
    }

    public t88(s98 s98Var, EditTextBoldCursor editTextBoldCursor, String str, HashMap hashMap) {
        this.e = s98Var;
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
