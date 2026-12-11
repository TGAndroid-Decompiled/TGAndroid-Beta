package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class n78 implements TextWatcher {
    public final byte a;
    public final EditTextBoldCursor b;
    public final String c;
    public final m88 d;

    public n78(m88 m88Var, EditTextBoldCursor editTextBoldCursor, String str, byte b) {
        this.a = b;
        this.d = m88Var;
        this.b = editTextBoldCursor;
        this.c = str;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        byte b = this.a;
        String str = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        m88 m88Var = this.d;
        switch (b) {
            case 0:
                m88Var.Q0(editTextBoldCursor, str, editable, false);
                return;
            case 1:
                int intValue = ((Integer) editTextBoldCursor.getTag()).intValue();
                int i = 0;
                while (true) {
                    if (i < editable.length()) {
                        char charAt = editable.charAt(i);
                        if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != ' ' && charAt != '\'' && charAt != ',' && charAt != '.' && charAt != '&' && charAt != '-' && charAt != '/'))) {
                            z = true;
                        } else {
                            i++;
                        }
                    } else {
                        z = false;
                    }
                }
                if (z && !m88Var.v0) {
                    editTextBoldCursor.setErrorText(jh6.M0(2131747107, null));
                    return;
                }
                m88Var.u0[intValue] = z;
                m88Var.Q0(editTextBoldCursor, str, editable, false);
                return;
            default:
                m88Var.Q0(editTextBoldCursor, str, editable, false);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }
}
