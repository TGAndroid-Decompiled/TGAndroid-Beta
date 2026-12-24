package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
public final class sq9 implements TextWatcher {
    public final wq9 a;

    public sq9(wq9 wq9Var) {
        this.a = wq9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        wq9 wq9Var = this.a;
        if (!wq9Var.j2 && wq9Var.f2 != null) {
            if (wq9Var.r2 && editable.length() > 0) {
                editable2 = editable;
                fx9.o(editable2, 0, editable.length(), 1, true, wq9Var.y2);
            } else {
                editable2 = editable;
            }
            if (!wq9Var.o2 && !wq9Var.k2 && !wq9Var.l2) {
                wq9Var.j2 = true;
                boolean z = false;
                for (int length = editable2.length() - 1; length >= 0; length--) {
                    if (editable2.charAt(length) == '\n') {
                        editable2.delete(length, length + 1);
                        z = true;
                    }
                }
                wq9Var.j2 = false;
                vq9 vq9Var = wq9Var.f2;
                if (z) {
                    vq9Var.T1(wq9Var);
                    return;
                } else {
                    vq9Var.H1(editable2);
                    return;
                }
            }
            wq9Var.f2.H1(editable2);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        vq9 vq9Var;
        wq9 wq9Var = this.a;
        if (!wq9Var.j2 && (vq9Var = wq9Var.f2) != null) {
            vq9Var.y(i2, i3);
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        wq9 wq9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            wq9Var.z2 = SystemClock.uptimeMillis();
        }
        boolean z = true;
        wq9Var.w2 = true;
        wq9Var.O();
        if (wq9Var.length() != 0) {
            z = false;
        }
        wq9Var.setLongClickable(z);
    }
}
