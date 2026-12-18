package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
public final class uv9 implements TextWatcher {
    public final yv9 a;

    public uv9(yv9 yv9Var) {
        this.a = yv9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        yv9 yv9Var = this.a;
        if (!yv9Var.m2 && yv9Var.i2 != null) {
            if (yv9Var.u2 && editable.length() > 0) {
                editable2 = editable;
                i2a.o(editable2, 0, editable.length(), 1, true, yv9Var.B2);
            } else {
                editable2 = editable;
            }
            if (!yv9Var.r2 && !yv9Var.n2 && !yv9Var.o2) {
                yv9Var.m2 = true;
                boolean z = false;
                for (int length = editable2.length() - 1; length >= 0; length--) {
                    if (editable2.charAt(length) == '\n') {
                        editable2.delete(length, length + 1);
                        z = true;
                    }
                }
                yv9Var.m2 = false;
                xv9 xv9Var = yv9Var.i2;
                if (z) {
                    xv9Var.F1(yv9Var);
                    return;
                } else {
                    xv9Var.w1(editable2);
                    return;
                }
            }
            yv9Var.i2.w1(editable2);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        xv9 xv9Var;
        yv9 yv9Var = this.a;
        if (!yv9Var.m2 && (xv9Var = yv9Var.i2) != null) {
            xv9Var.u(i2, i3);
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        yv9 yv9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            yv9Var.C2 = SystemClock.uptimeMillis();
        }
        boolean z = true;
        yv9Var.z2 = true;
        yv9Var.O();
        if (yv9Var.length() != 0) {
            z = false;
        }
        yv9Var.setLongClickable(z);
    }
}
