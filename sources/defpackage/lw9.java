package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
public final class lw9 implements TextWatcher {
    public final pw9 a;

    public lw9(pw9 pw9Var) {
        this.a = pw9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        pw9 pw9Var = this.a;
        if (!pw9Var.m2 && pw9Var.i2 != null) {
            if (pw9Var.u2 && editable.length() > 0) {
                editable2 = editable;
                x2a.o(editable2, 0, editable.length(), 1, true, pw9Var.B2);
            } else {
                editable2 = editable;
            }
            if (!pw9Var.r2 && !pw9Var.n2 && !pw9Var.o2) {
                pw9Var.m2 = true;
                boolean z = false;
                for (int length = editable2.length() - 1; length >= 0; length--) {
                    if (editable2.charAt(length) == '\n') {
                        editable2.delete(length, length + 1);
                        z = true;
                    }
                }
                pw9Var.m2 = false;
                ow9 ow9Var = pw9Var.i2;
                if (z) {
                    ow9Var.E1(pw9Var);
                    return;
                } else {
                    ow9Var.u1(editable2);
                    return;
                }
            }
            pw9Var.i2.u1(editable2);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ow9 ow9Var;
        pw9 pw9Var = this.a;
        if (!pw9Var.m2 && (ow9Var = pw9Var.i2) != null) {
            ow9Var.t(i2, i3);
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        pw9 pw9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            pw9Var.C2 = SystemClock.uptimeMillis();
        }
        boolean z = true;
        pw9Var.z2 = true;
        pw9Var.O();
        if (pw9Var.length() != 0) {
            z = false;
        }
        pw9Var.setLongClickable(z);
    }
}
