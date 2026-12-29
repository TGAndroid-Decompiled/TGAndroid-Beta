package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
public final class sp9 implements TextWatcher {
    public final wp9 a;

    public sp9(wp9 wp9Var) {
        this.a = wp9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        wp9 wp9Var = this.a;
        if (!wp9Var.m2 && wp9Var.i2 != null) {
            if (wp9Var.u2 && editable.length() > 0) {
                editable2 = editable;
                dw9.o(editable2, 0, editable.length(), 1, true, wp9Var.B2);
            } else {
                editable2 = editable;
            }
            if (!wp9Var.r2 && !wp9Var.n2 && !wp9Var.o2) {
                wp9Var.m2 = true;
                boolean z = false;
                for (int length = editable2.length() - 1; length >= 0; length--) {
                    if (editable2.charAt(length) == '\n') {
                        editable2.delete(length, length + 1);
                        z = true;
                    }
                }
                wp9Var.m2 = false;
                vp9 vp9Var = wp9Var.i2;
                if (z) {
                    vp9Var.C1(wp9Var);
                    return;
                } else {
                    vp9Var.i1(editable2);
                    return;
                }
            }
            wp9Var.i2.i1(editable2);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        vp9 vp9Var;
        wp9 wp9Var = this.a;
        if (!wp9Var.m2 && (vp9Var = wp9Var.i2) != null) {
            vp9Var.x(i2, i3);
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        wp9 wp9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            wp9Var.C2 = SystemClock.uptimeMillis();
        }
        boolean z = true;
        wp9Var.z2 = true;
        wp9Var.O();
        if (wp9Var.length() != 0) {
            z = false;
        }
        wp9Var.setLongClickable(z);
    }
}
