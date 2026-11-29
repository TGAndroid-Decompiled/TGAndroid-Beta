package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class d38 implements TextWatcher {
    public final int a;
    public final f38 b;

    public d38(f38 f38Var, int i) {
        this.b = f38Var;
        this.a = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        f38 f38Var = this.b;
        if (!f38Var.I && (length = editable.length()) >= 1) {
            int i = this.a;
            if (length > 1) {
                String obj = editable.toString();
                f38Var.I = true;
                for (int i2 = 0; i2 < Math.min(f38Var.P - i, length); i2++) {
                    if (i2 == 0) {
                        editable.replace(0, length, obj.substring(i2, i2 + 1));
                    } else {
                        f38Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                    }
                }
                f38Var.I = false;
            }
            if (i != f38Var.P - 1) {
                int i3 = i + 1;
                EditTextBoldCursor editTextBoldCursor = f38Var.d[i3];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                f38Var.d[i3].requestFocus();
            }
            int i4 = f38Var.P;
            if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
                code = f38Var.getCode();
                if (code.length() == f38Var.P) {
                    f38Var.h(null);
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
