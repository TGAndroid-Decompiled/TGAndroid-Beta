package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class db8 implements TextWatcher {
    public final int a;
    public final fb8 b;

    public db8(fb8 fb8Var, int i) {
        this.b = fb8Var;
        this.a = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        fb8 fb8Var = this.b;
        if (!fb8Var.I && (length = editable.length()) >= 1) {
            int i = this.a;
            if (length > 1) {
                String obj = editable.toString();
                fb8Var.I = true;
                for (int i2 = 0; i2 < Math.min(fb8Var.P - i, length); i2++) {
                    if (i2 == 0) {
                        editable.replace(0, length, obj.substring(i2, i2 + 1));
                    } else {
                        fb8Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                    }
                }
                fb8Var.I = false;
            }
            if (i != fb8Var.P - 1) {
                int i3 = i + 1;
                EditTextBoldCursor editTextBoldCursor = fb8Var.d[i3];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                fb8Var.d[i3].requestFocus();
            }
            int i4 = fb8Var.P;
            if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
                code = fb8Var.getCode();
                if (code.length() == fb8Var.P) {
                    fb8Var.h(null);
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
