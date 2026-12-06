package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class l78 implements TextWatcher {
    public final int a;
    public final n78 b;

    public l78(n78 n78Var, int i) {
        this.b = n78Var;
        this.a = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        n78 n78Var = this.b;
        if (!n78Var.I && (length = editable.length()) >= 1) {
            int i = this.a;
            if (length > 1) {
                String obj = editable.toString();
                n78Var.I = true;
                for (int i2 = 0; i2 < Math.min(n78Var.P - i, length); i2++) {
                    if (i2 == 0) {
                        editable.replace(0, length, obj.substring(i2, i2 + 1));
                    } else {
                        n78Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                    }
                }
                n78Var.I = false;
            }
            if (i != n78Var.P - 1) {
                int i3 = i + 1;
                EditTextBoldCursor editTextBoldCursor = n78Var.d[i3];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                n78Var.d[i3].requestFocus();
            }
            int i4 = n78Var.P;
            if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
                code = n78Var.getCode();
                if (code.length() == n78Var.P) {
                    n78Var.h(null);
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
