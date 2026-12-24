package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
public final class lx9 implements TextWatcher {
    public final px9 a;

    public lx9(px9 px9Var) {
        this.a = px9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        px9 px9Var = this.a;
        if (!px9Var.m2 && px9Var.i2 != null) {
            if (px9Var.u2 && editable.length() > 0) {
                editable2 = editable;
                y3a.o(editable2, 0, editable.length(), 1, true, px9Var.B2);
            } else {
                editable2 = editable;
            }
            if (!px9Var.r2 && !px9Var.n2 && !px9Var.o2) {
                px9Var.m2 = true;
                boolean z = false;
                for (int length = editable2.length() - 1; length >= 0; length--) {
                    if (editable2.charAt(length) == '\n') {
                        editable2.delete(length, length + 1);
                        z = true;
                    }
                }
                px9Var.m2 = false;
                ox9 ox9Var = px9Var.i2;
                if (z) {
                    ox9Var.F1(px9Var);
                    return;
                } else {
                    ox9Var.v1(editable2);
                    return;
                }
            }
            px9Var.i2.v1(editable2);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ox9 ox9Var;
        px9 px9Var = this.a;
        if (!px9Var.m2 && (ox9Var = px9Var.i2) != null) {
            ox9Var.t(i2, i3);
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        px9 px9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            px9Var.C2 = SystemClock.uptimeMillis();
        }
        boolean z = true;
        px9Var.z2 = true;
        px9Var.O();
        if (px9Var.length() != 0) {
            z = false;
        }
        px9Var.setLongClickable(z);
    }
}
