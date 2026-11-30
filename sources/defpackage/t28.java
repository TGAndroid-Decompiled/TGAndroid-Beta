package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class t28 implements TextWatcher {
    public final int a;
    public final v28 b;

    public t28(v28 v28Var, int i) {
        this.b = v28Var;
        this.a = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        v28 v28Var = this.b;
        if (!v28Var.I && (length = editable.length()) >= 1) {
            int i = this.a;
            if (length > 1) {
                String obj = editable.toString();
                v28Var.I = true;
                for (int i2 = 0; i2 < Math.min(v28Var.P - i, length); i2++) {
                    if (i2 == 0) {
                        editable.replace(0, length, obj.substring(i2, i2 + 1));
                    } else {
                        v28Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                    }
                }
                v28Var.I = false;
            }
            if (i != v28Var.P - 1) {
                int i3 = i + 1;
                EditTextBoldCursor editTextBoldCursor = v28Var.d[i3];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                v28Var.d[i3].requestFocus();
            }
            int i4 = v28Var.P;
            if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
                code = v28Var.getCode();
                if (code.length() == v28Var.P) {
                    v28Var.h(null);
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
