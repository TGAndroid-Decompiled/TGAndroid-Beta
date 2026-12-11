package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
public final class ln9 implements TextWatcher {
    public final pn9 a;

    public ln9(pn9 pn9Var) {
        this.a = pn9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        pn9 pn9Var = this.a;
        if (!pn9Var.j2 && pn9Var.f2 != null) {
            if (pn9Var.r2 && editable.length() > 0) {
                editable2 = editable;
                zt9.o(editable2, 0, editable.length(), 1, true, pn9Var.y2);
            } else {
                editable2 = editable;
            }
            if (!pn9Var.o2 && !pn9Var.k2 && !pn9Var.l2) {
                pn9Var.j2 = true;
                boolean z = false;
                for (int length = editable2.length() - 1; length >= 0; length--) {
                    if (editable2.charAt(length) == '\n') {
                        editable2.delete(length, length + 1);
                        z = true;
                    }
                }
                pn9Var.j2 = false;
                on9 on9Var = pn9Var.f2;
                if (z) {
                    on9Var.M(pn9Var);
                    return;
                } else {
                    on9Var.I(editable2);
                    return;
                }
            }
            pn9Var.f2.I(editable2);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        on9 on9Var;
        pn9 pn9Var = this.a;
        if (!pn9Var.j2 && (on9Var = pn9Var.f2) != null) {
            on9Var.k(i2, i3);
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        pn9 pn9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            pn9Var.z2 = SystemClock.uptimeMillis();
        }
        boolean z = true;
        pn9Var.w2 = true;
        pn9Var.O();
        if (pn9Var.length() != 0) {
            z = false;
        }
        pn9Var.setLongClickable(z);
    }
}
