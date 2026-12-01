package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
public final class sk9 implements TextWatcher {
    public final wk9 a;

    public sk9(wk9 wk9Var) {
        this.a = wk9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        wk9 wk9Var = this.a;
        if (!wk9Var.j2 && wk9Var.f2 != null) {
            if (wk9Var.r2 && editable.length() > 0) {
                editable2 = editable;
                fr9.o(editable2, 0, editable.length(), 1, true, wk9Var.y2);
            } else {
                editable2 = editable;
            }
            if (!wk9Var.o2 && !wk9Var.k2 && !wk9Var.l2) {
                wk9Var.j2 = true;
                boolean z = false;
                for (int length = editable2.length() - 1; length >= 0; length--) {
                    if (editable2.charAt(length) == '\n') {
                        editable2.delete(length, length + 1);
                        z = true;
                    }
                }
                wk9Var.j2 = false;
                vk9 vk9Var = wk9Var.f2;
                if (z) {
                    vk9Var.W(wk9Var);
                    return;
                } else {
                    vk9Var.T(editable2);
                    return;
                }
            }
            wk9Var.f2.T(editable2);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        vk9 vk9Var;
        wk9 wk9Var = this.a;
        if (!wk9Var.j2 && (vk9Var = wk9Var.f2) != null) {
            vk9Var.m(i2, i3);
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        wk9 wk9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            wk9Var.z2 = SystemClock.uptimeMillis();
        }
        boolean z = true;
        wk9Var.w2 = true;
        wk9Var.N();
        if (wk9Var.length() != 0) {
            z = false;
        }
        wk9Var.setLongClickable(z);
    }
}
