package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class fg8 implements TextWatcher {
    public final int a;
    public final hg8 b;

    public fg8(hg8 hg8Var, int i) {
        this.b = hg8Var;
        this.a = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        hg8 hg8Var = this.b;
        if (!hg8Var.L && (length = editable.length()) >= 1) {
            int i = this.a;
            if (length > 1) {
                String obj = editable.toString();
                hg8Var.L = true;
                for (int i2 = 0; i2 < Math.min(hg8Var.S - i, length); i2++) {
                    if (i2 == 0) {
                        editable.replace(0, length, obj.substring(i2, i2 + 1));
                    } else {
                        hg8Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                    }
                }
                hg8Var.L = false;
            }
            if (i != hg8Var.S - 1) {
                int i3 = i + 1;
                EditTextBoldCursor editTextBoldCursor = hg8Var.d[i3];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                hg8Var.d[i3].requestFocus();
            }
            int i4 = hg8Var.S;
            if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
                code = hg8Var.getCode();
                if (code.length() == hg8Var.S) {
                    hg8Var.h(null);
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
