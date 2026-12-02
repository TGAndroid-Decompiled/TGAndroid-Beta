package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class u58 implements TextWatcher {
    public final int a;
    public final x58 b;

    public u58(x58 x58Var, int i) {
        this.b = x58Var;
        this.a = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        x58 x58Var = this.b;
        if (!x58Var.I && (length = editable.length()) >= 1) {
            int i = this.a;
            if (length > 1) {
                String obj = editable.toString();
                x58Var.I = true;
                for (int i2 = 0; i2 < Math.min(x58Var.P - i, length); i2++) {
                    if (i2 == 0) {
                        editable.replace(0, length, obj.substring(i2, i2 + 1));
                    } else {
                        x58Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                    }
                }
                x58Var.I = false;
            }
            if (i != x58Var.P - 1) {
                int i3 = i + 1;
                EditTextBoldCursor editTextBoldCursor = x58Var.d[i3];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                x58Var.d[i3].requestFocus();
            }
            int i4 = x58Var.P;
            if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
                code = x58Var.getCode();
                if (code.length() == x58Var.P) {
                    x58Var.h(null);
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
