package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class e58 implements TextWatcher {
    public final int a;
    public final h58 b;

    public e58(h58 h58Var, int i) {
        this.b = h58Var;
        this.a = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        h58 h58Var = this.b;
        if (!h58Var.I && (length = editable.length()) >= 1) {
            int i = this.a;
            if (length > 1) {
                String obj = editable.toString();
                h58Var.I = true;
                for (int i2 = 0; i2 < Math.min(h58Var.P - i, length); i2++) {
                    if (i2 == 0) {
                        editable.replace(0, length, obj.substring(i2, i2 + 1));
                    } else {
                        h58Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                    }
                }
                h58Var.I = false;
            }
            if (i != h58Var.P - 1) {
                int i3 = i + 1;
                EditTextBoldCursor editTextBoldCursor = h58Var.d[i3];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                h58Var.d[i3].requestFocus();
            }
            int i4 = h58Var.P;
            if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
                code = h58Var.getCode();
                if (code.length() == h58Var.P) {
                    h58Var.h(null);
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
