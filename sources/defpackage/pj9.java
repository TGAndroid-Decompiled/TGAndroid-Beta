package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
public final class pj9 implements TextWatcher {
    public final tj9 a;

    public pj9(tj9 tj9Var) {
        this.a = tj9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        tj9 tj9Var = this.a;
        if (!tj9Var.j2 && tj9Var.f2 != null) {
            if (tj9Var.r2 && editable.length() > 0) {
                editable2 = editable;
                cq9.o(editable2, 0, editable.length(), 1, true, tj9Var.y2);
            } else {
                editable2 = editable;
            }
            if (!tj9Var.o2 && !tj9Var.k2 && !tj9Var.l2) {
                tj9Var.j2 = true;
                boolean z = false;
                for (int length = editable2.length() - 1; length >= 0; length--) {
                    if (editable2.charAt(length) == '\n') {
                        editable2.delete(length, length + 1);
                        z = true;
                    }
                }
                tj9Var.j2 = false;
                sj9 sj9Var = tj9Var.f2;
                if (z) {
                    sj9Var.Q(tj9Var);
                    return;
                } else {
                    sj9Var.M(editable2);
                    return;
                }
            }
            tj9Var.f2.M(editable2);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        sj9 sj9Var;
        tj9 tj9Var = this.a;
        if (!tj9Var.j2 && (sj9Var = tj9Var.f2) != null) {
            sj9Var.m(i2, i3);
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        tj9 tj9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            tj9Var.z2 = SystemClock.uptimeMillis();
        }
        boolean z = true;
        tj9Var.w2 = true;
        tj9Var.N();
        if (tj9Var.length() != 0) {
            z = false;
        }
        tj9Var.setLongClickable(z);
    }
}
