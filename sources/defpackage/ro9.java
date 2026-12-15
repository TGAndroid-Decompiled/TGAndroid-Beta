package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
public final class ro9 implements TextWatcher {
    public final vo9 a;

    public ro9(vo9 vo9Var) {
        this.a = vo9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        vo9 vo9Var = this.a;
        if (!vo9Var.j2 && vo9Var.f2 != null) {
            if (vo9Var.r2 && editable.length() > 0) {
                editable2 = editable;
                ev9.o(editable2, 0, editable.length(), 1, true, vo9Var.y2);
            } else {
                editable2 = editable;
            }
            if (!vo9Var.o2 && !vo9Var.k2 && !vo9Var.l2) {
                vo9Var.j2 = true;
                boolean z = false;
                for (int length = editable2.length() - 1; length >= 0; length--) {
                    if (editable2.charAt(length) == '\n') {
                        editable2.delete(length, length + 1);
                        z = true;
                    }
                }
                vo9Var.j2 = false;
                uo9 uo9Var = vo9Var.f2;
                if (z) {
                    uo9Var.F1(vo9Var);
                    return;
                } else {
                    uo9Var.l1(editable2);
                    return;
                }
            }
            vo9Var.f2.l1(editable2);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        uo9 uo9Var;
        vo9 vo9Var = this.a;
        if (!vo9Var.j2 && (uo9Var = vo9Var.f2) != null) {
            uo9Var.z(i2, i3);
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        vo9 vo9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            vo9Var.z2 = SystemClock.uptimeMillis();
        }
        boolean z = true;
        vo9Var.w2 = true;
        vo9Var.O();
        if (vo9Var.length() != 0) {
            z = false;
        }
        vo9Var.setLongClickable(z);
    }
}
