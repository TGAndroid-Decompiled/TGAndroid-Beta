package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class a48 implements TextWatcher {
    public final int a;
    public final c48 b;

    public a48(c48 c48Var, int i) {
        this.b = c48Var;
        this.a = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        c48 c48Var = this.b;
        if (!c48Var.I && (length = editable.length()) >= 1) {
            int i = this.a;
            if (length > 1) {
                String obj = editable.toString();
                c48Var.I = true;
                for (int i2 = 0; i2 < Math.min(c48Var.P - i, length); i2++) {
                    if (i2 == 0) {
                        editable.replace(0, length, obj.substring(i2, i2 + 1));
                    } else {
                        c48Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                    }
                }
                c48Var.I = false;
            }
            if (i != c48Var.P - 1) {
                int i3 = i + 1;
                EditTextBoldCursor editTextBoldCursor = c48Var.d[i3];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                c48Var.d[i3].requestFocus();
            }
            int i4 = c48Var.P;
            if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
                code = c48Var.getCode();
                if (code.length() == c48Var.P) {
                    c48Var.h(null);
                }
            }
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
