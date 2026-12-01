package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class a58 implements TextWatcher {
    public final int a;
    public final d58 b;

    public a58(d58 d58Var, int i) {
        this.b = d58Var;
        this.a = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        d58 d58Var = this.b;
        if (!d58Var.I && (length = editable.length()) >= 1) {
            int i = this.a;
            if (length > 1) {
                String obj = editable.toString();
                d58Var.I = true;
                for (int i2 = 0; i2 < Math.min(d58Var.P - i, length); i2++) {
                    if (i2 == 0) {
                        editable.replace(0, length, obj.substring(i2, i2 + 1));
                    } else {
                        d58Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                    }
                }
                d58Var.I = false;
            }
            if (i != d58Var.P - 1) {
                int i3 = i + 1;
                EditTextBoldCursor editTextBoldCursor = d58Var.d[i3];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                d58Var.d[i3].requestFocus();
            }
            int i4 = d58Var.P;
            if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
                code = d58Var.getCode();
                if (code.length() == d58Var.P) {
                    d58Var.h(null);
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
