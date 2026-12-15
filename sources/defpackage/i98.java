package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class i98 implements TextWatcher {
    public final int a;
    public final k98 b;

    public i98(k98 k98Var, int i) {
        this.b = k98Var;
        this.a = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        k98 k98Var = this.b;
        if (!k98Var.I && (length = editable.length()) >= 1) {
            int i = this.a;
            if (length > 1) {
                String obj = editable.toString();
                k98Var.I = true;
                for (int i2 = 0; i2 < Math.min(k98Var.P - i, length); i2++) {
                    if (i2 == 0) {
                        editable.replace(0, length, obj.substring(i2, i2 + 1));
                    } else {
                        k98Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                    }
                }
                k98Var.I = false;
            }
            if (i != k98Var.P - 1) {
                int i3 = i + 1;
                EditTextBoldCursor editTextBoldCursor = k98Var.d[i3];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                k98Var.d[i3].requestFocus();
            }
            int i4 = k98Var.P;
            if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
                code = k98Var.getCode();
                if (code.length() == k98Var.P) {
                    k98Var.h(null);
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
