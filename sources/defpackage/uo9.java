package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
public final class uo9 implements TextWatcher {
    public final yo9 a;

    public uo9(yo9 yo9Var) {
        this.a = yo9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        yo9 yo9Var = this.a;
        if (!yo9Var.j2 && yo9Var.f2 != null) {
            if (yo9Var.r2 && editable.length() > 0) {
                editable2 = editable;
                hv9.o(editable2, 0, editable.length(), 1, true, yo9Var.y2);
            } else {
                editable2 = editable;
            }
            if (!yo9Var.o2 && !yo9Var.k2 && !yo9Var.l2) {
                yo9Var.j2 = true;
                boolean z = false;
                for (int length = editable2.length() - 1; length >= 0; length--) {
                    if (editable2.charAt(length) == '\n') {
                        editable2.delete(length, length + 1);
                        z = true;
                    }
                }
                yo9Var.j2 = false;
                xo9 xo9Var = yo9Var.f2;
                if (z) {
                    xo9Var.F1(yo9Var);
                    return;
                } else {
                    xo9Var.l1(editable2);
                    return;
                }
            }
            yo9Var.f2.l1(editable2);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        xo9 xo9Var;
        yo9 yo9Var = this.a;
        if (!yo9Var.j2 && (xo9Var = yo9Var.f2) != null) {
            xo9Var.z(i2, i3);
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        yo9 yo9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            yo9Var.z2 = SystemClock.uptimeMillis();
        }
        boolean z = true;
        yo9Var.w2 = true;
        yo9Var.O();
        if (yo9Var.length() != 0) {
            z = false;
        }
        yo9Var.setLongClickable(z);
    }
}
