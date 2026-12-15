package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
public final class vo9 implements TextWatcher {
    public final zo9 a;

    public vo9(zo9 zo9Var) {
        this.a = zo9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        zo9 zo9Var = this.a;
        if (!zo9Var.j2 && zo9Var.f2 != null) {
            if (zo9Var.r2 && editable.length() > 0) {
                editable2 = editable;
                iv9.o(editable2, 0, editable.length(), 1, true, zo9Var.y2);
            } else {
                editable2 = editable;
            }
            if (!zo9Var.o2 && !zo9Var.k2 && !zo9Var.l2) {
                zo9Var.j2 = true;
                boolean z = false;
                for (int length = editable2.length() - 1; length >= 0; length--) {
                    if (editable2.charAt(length) == '\n') {
                        editable2.delete(length, length + 1);
                        z = true;
                    }
                }
                zo9Var.j2 = false;
                yo9 yo9Var = zo9Var.f2;
                if (z) {
                    yo9Var.F1(zo9Var);
                    return;
                } else {
                    yo9Var.l1(editable2);
                    return;
                }
            }
            zo9Var.f2.l1(editable2);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        yo9 yo9Var;
        zo9 zo9Var = this.a;
        if (!zo9Var.j2 && (yo9Var = zo9Var.f2) != null) {
            yo9Var.z(i2, i3);
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        zo9 zo9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            zo9Var.z2 = SystemClock.uptimeMillis();
        }
        boolean z = true;
        zo9Var.w2 = true;
        zo9Var.O();
        if (zo9Var.length() != 0) {
            z = false;
        }
        zo9Var.setLongClickable(z);
    }
}
