package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class g88 implements TextWatcher {
    public final int a;
    public final i88 b;

    public g88(i88 i88Var, int i) {
        this.b = i88Var;
        this.a = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        i88 i88Var = this.b;
        if (!i88Var.I && (length = editable.length()) >= 1) {
            int i = this.a;
            if (length > 1) {
                String obj = editable.toString();
                i88Var.I = true;
                for (int i2 = 0; i2 < Math.min(i88Var.P - i, length); i2++) {
                    if (i2 == 0) {
                        editable.replace(0, length, obj.substring(i2, i2 + 1));
                    } else {
                        i88Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                    }
                }
                i88Var.I = false;
            }
            if (i != i88Var.P - 1) {
                int i3 = i + 1;
                EditTextBoldCursor editTextBoldCursor = i88Var.d[i3];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                i88Var.d[i3].requestFocus();
            }
            int i4 = i88Var.P;
            if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
                code = i88Var.getCode();
                if (code.length() == i88Var.P) {
                    i88Var.h(null);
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
