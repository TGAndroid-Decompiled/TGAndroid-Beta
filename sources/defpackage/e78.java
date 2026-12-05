package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class e78 implements TextWatcher {
    public final int a;
    public final g78 b;

    public e78(g78 g78Var, int i) {
        this.b = g78Var;
        this.a = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        g78 g78Var = this.b;
        if (!g78Var.I && (length = editable.length()) >= 1) {
            int i = this.a;
            if (length > 1) {
                String obj = editable.toString();
                g78Var.I = true;
                for (int i2 = 0; i2 < Math.min(g78Var.P - i, length); i2++) {
                    if (i2 == 0) {
                        editable.replace(0, length, obj.substring(i2, i2 + 1));
                    } else {
                        g78Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                    }
                }
                g78Var.I = false;
            }
            if (i != g78Var.P - 1) {
                int i3 = i + 1;
                EditTextBoldCursor editTextBoldCursor = g78Var.d[i3];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                g78Var.d[i3].requestFocus();
            }
            int i4 = g78Var.P;
            if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
                code = g78Var.getCode();
                if (code.length() == g78Var.P) {
                    g78Var.h(null);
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
