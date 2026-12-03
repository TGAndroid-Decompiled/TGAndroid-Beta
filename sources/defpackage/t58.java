package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class t58 implements TextWatcher {
    public final int a;
    public final w58 b;

    public t58(w58 w58Var, int i) {
        this.b = w58Var;
        this.a = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        w58 w58Var = this.b;
        if (!w58Var.I && (length = editable.length()) >= 1) {
            int i = this.a;
            if (length > 1) {
                String obj = editable.toString();
                w58Var.I = true;
                for (int i2 = 0; i2 < Math.min(w58Var.P - i, length); i2++) {
                    if (i2 == 0) {
                        editable.replace(0, length, obj.substring(i2, i2 + 1));
                    } else {
                        w58Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                    }
                }
                w58Var.I = false;
            }
            if (i != w58Var.P - 1) {
                int i3 = i + 1;
                EditTextBoldCursor editTextBoldCursor = w58Var.d[i3];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                w58Var.d[i3].requestFocus();
            }
            int i4 = w58Var.P;
            if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
                code = w58Var.getCode();
                if (code.length() == w58Var.P) {
                    w58Var.h(null);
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
