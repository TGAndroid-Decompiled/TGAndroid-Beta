package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
public final class pm9 implements TextWatcher {
    public final tm9 a;

    public pm9(tm9 tm9Var) {
        this.a = tm9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        tm9 tm9Var = this.a;
        if (!tm9Var.j2 && tm9Var.f2 != null) {
            if (tm9Var.r2 && editable.length() > 0) {
                editable2 = editable;
                bt9.o(editable2, 0, editable.length(), 1, true, tm9Var.y2);
            } else {
                editable2 = editable;
            }
            if (!tm9Var.o2 && !tm9Var.k2 && !tm9Var.l2) {
                tm9Var.j2 = true;
                boolean z = false;
                for (int length = editable2.length() - 1; length >= 0; length--) {
                    if (editable2.charAt(length) == '\n') {
                        editable2.delete(length, length + 1);
                        z = true;
                    }
                }
                tm9Var.j2 = false;
                sm9 sm9Var = tm9Var.f2;
                if (z) {
                    sm9Var.P(tm9Var);
                    return;
                } else {
                    sm9Var.M(editable2);
                    return;
                }
            }
            tm9Var.f2.M(editable2);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        sm9 sm9Var;
        tm9 tm9Var = this.a;
        if (!tm9Var.j2 && (sm9Var = tm9Var.f2) != null) {
            sm9Var.p(i2, i3);
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        tm9 tm9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            tm9Var.z2 = SystemClock.uptimeMillis();
        }
        boolean z = true;
        tm9Var.w2 = true;
        tm9Var.O();
        if (tm9Var.length() != 0) {
            z = false;
        }
        tm9Var.setLongClickable(z);
    }
}
