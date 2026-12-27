package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
public final class ex9 implements TextWatcher {
    public final ix9 a;

    public ex9(ix9 ix9Var) {
        this.a = ix9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        ix9 ix9Var = this.a;
        if (!ix9Var.m2 && ix9Var.i2 != null) {
            if (ix9Var.u2 && editable.length() > 0) {
                editable2 = editable;
                r3a.o(editable2, 0, editable.length(), 1, true, ix9Var.B2);
            } else {
                editable2 = editable;
            }
            if (!ix9Var.r2 && !ix9Var.n2 && !ix9Var.o2) {
                ix9Var.m2 = true;
                boolean z = false;
                for (int length = editable2.length() - 1; length >= 0; length--) {
                    if (editable2.charAt(length) == '\n') {
                        editable2.delete(length, length + 1);
                        z = true;
                    }
                }
                ix9Var.m2 = false;
                hx9 hx9Var = ix9Var.i2;
                if (z) {
                    hx9Var.I1(ix9Var);
                    return;
                } else {
                    hx9Var.z1(editable2);
                    return;
                }
            }
            ix9Var.i2.z1(editable2);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        hx9 hx9Var;
        ix9 ix9Var = this.a;
        if (!ix9Var.m2 && (hx9Var = ix9Var.i2) != null) {
            hx9Var.v(i2, i3);
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ix9 ix9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            ix9Var.C2 = SystemClock.uptimeMillis();
        }
        boolean z = true;
        ix9Var.z2 = true;
        ix9Var.O();
        if (ix9Var.length() != 0) {
            z = false;
        }
        ix9Var.setLongClickable(z);
    }
}
