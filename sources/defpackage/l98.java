package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class l98 implements TextWatcher {
    public final int a;
    public final n98 b;

    public l98(n98 n98Var, int i) {
        this.b = n98Var;
        this.a = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        n98 n98Var = this.b;
        if (!n98Var.I && (length = editable.length()) >= 1) {
            int i = this.a;
            if (length > 1) {
                String obj = editable.toString();
                n98Var.I = true;
                for (int i2 = 0; i2 < Math.min(n98Var.P - i, length); i2++) {
                    if (i2 == 0) {
                        editable.replace(0, length, obj.substring(i2, i2 + 1));
                    } else {
                        n98Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                    }
                }
                n98Var.I = false;
            }
            if (i != n98Var.P - 1) {
                int i3 = i + 1;
                EditTextBoldCursor editTextBoldCursor = n98Var.d[i3];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                n98Var.d[i3].requestFocus();
            }
            int i4 = n98Var.P;
            if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
                code = n98Var.getCode();
                if (code.length() == n98Var.P) {
                    n98Var.h(null);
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
