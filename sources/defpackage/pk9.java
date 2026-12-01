package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
public final class pk9 implements TextWatcher {
    public final tk9 a;

    public pk9(tk9 tk9Var) {
        this.a = tk9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        tk9 tk9Var = this.a;
        if (!tk9Var.j2 && tk9Var.f2 != null) {
            if (tk9Var.r2 && editable.length() > 0) {
                editable2 = editable;
                cr9.o(editable2, 0, editable.length(), 1, true, tk9Var.y2);
            } else {
                editable2 = editable;
            }
            if (!tk9Var.o2 && !tk9Var.k2 && !tk9Var.l2) {
                tk9Var.j2 = true;
                boolean z = false;
                for (int length = editable2.length() - 1; length >= 0; length--) {
                    if (editable2.charAt(length) == '\n') {
                        editable2.delete(length, length + 1);
                        z = true;
                    }
                }
                tk9Var.j2 = false;
                sk9 sk9Var = tk9Var.f2;
                if (z) {
                    sk9Var.W(tk9Var);
                    return;
                } else {
                    sk9Var.T(editable2);
                    return;
                }
            }
            tk9Var.f2.T(editable2);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        sk9 sk9Var;
        tk9 tk9Var = this.a;
        if (!tk9Var.j2 && (sk9Var = tk9Var.f2) != null) {
            sk9Var.m(i2, i3);
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        tk9 tk9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            tk9Var.z2 = SystemClock.uptimeMillis();
        }
        boolean z = true;
        tk9Var.w2 = true;
        tk9Var.N();
        if (tk9Var.length() != 0) {
            z = false;
        }
        tk9Var.setLongClickable(z);
    }
}
