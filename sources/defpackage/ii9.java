package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
public final class ii9 implements TextWatcher {
    public final mi9 a;

    public ii9(mi9 mi9Var) {
        this.a = mi9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        mi9 mi9Var = this.a;
        if (!mi9Var.j2 && mi9Var.f2 != null) {
            if (mi9Var.r2 && editable.length() > 0) {
                editable2 = editable;
                uo9.o(editable2, 0, editable.length(), 1, true, mi9Var.y2);
            } else {
                editable2 = editable;
            }
            if (!mi9Var.o2 && !mi9Var.k2 && !mi9Var.l2) {
                mi9Var.j2 = true;
                boolean z = false;
                for (int length = editable2.length() - 1; length >= 0; length--) {
                    if (editable2.charAt(length) == '\n') {
                        editable2.delete(length, length + 1);
                        z = true;
                    }
                }
                mi9Var.j2 = false;
                li9 li9Var = mi9Var.f2;
                if (z) {
                    li9Var.U(mi9Var);
                    return;
                } else {
                    li9Var.Q(editable2);
                    return;
                }
            }
            mi9Var.f2.Q(editable2);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        li9 li9Var;
        mi9 mi9Var = this.a;
        if (!mi9Var.j2 && (li9Var = mi9Var.f2) != null) {
            li9Var.l(i2, i3);
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        mi9 mi9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            mi9Var.z2 = SystemClock.uptimeMillis();
        }
        boolean z = true;
        mi9Var.w2 = true;
        mi9Var.N();
        if (mi9Var.length() != 0) {
            z = false;
        }
        mi9Var.setLongClickable(z);
    }
}
