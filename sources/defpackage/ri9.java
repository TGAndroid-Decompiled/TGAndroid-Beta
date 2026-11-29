package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
public final class ri9 implements TextWatcher {
    public final vi9 a;

    public ri9(vi9 vi9Var) {
        this.a = vi9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        vi9 vi9Var = this.a;
        if (!vi9Var.j2 && vi9Var.f2 != null) {
            if (vi9Var.r2 && editable.length() > 0) {
                editable2 = editable;
                ep9.o(editable2, 0, editable.length(), 1, true, vi9Var.y2);
            } else {
                editable2 = editable;
            }
            if (!vi9Var.o2 && !vi9Var.k2 && !vi9Var.l2) {
                vi9Var.j2 = true;
                boolean z = false;
                for (int length = editable2.length() - 1; length >= 0; length--) {
                    if (editable2.charAt(length) == '\n') {
                        editable2.delete(length, length + 1);
                        z = true;
                    }
                }
                vi9Var.j2 = false;
                ui9 ui9Var = vi9Var.f2;
                if (z) {
                    ui9Var.P(vi9Var);
                    return;
                } else {
                    ui9Var.M(editable2);
                    return;
                }
            }
            vi9Var.f2.M(editable2);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ui9 ui9Var;
        vi9 vi9Var = this.a;
        if (!vi9Var.j2 && (ui9Var = vi9Var.f2) != null) {
            ui9Var.m(i2, i3);
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        vi9 vi9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            vi9Var.z2 = SystemClock.uptimeMillis();
        }
        boolean z = true;
        vi9Var.w2 = true;
        vi9Var.N();
        if (vi9Var.length() != 0) {
            z = false;
        }
        vi9Var.setLongClickable(z);
    }
}
