package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
public final class il9 implements TextWatcher {
    public final ml9 a;

    public il9(ml9 ml9Var) {
        this.a = ml9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        ml9 ml9Var = this.a;
        if (!ml9Var.j2 && ml9Var.f2 != null) {
            if (ml9Var.r2 && editable.length() > 0) {
                editable2 = editable;
                vr9.o(editable2, 0, editable.length(), 1, true, ml9Var.y2);
            } else {
                editable2 = editable;
            }
            if (!ml9Var.o2 && !ml9Var.k2 && !ml9Var.l2) {
                ml9Var.j2 = true;
                boolean z = false;
                for (int length = editable2.length() - 1; length >= 0; length--) {
                    if (editable2.charAt(length) == '\n') {
                        editable2.delete(length, length + 1);
                        z = true;
                    }
                }
                ml9Var.j2 = false;
                ll9 ll9Var = ml9Var.f2;
                if (z) {
                    ll9Var.P(ml9Var);
                    return;
                } else {
                    ll9Var.O(editable2);
                    return;
                }
            }
            ml9Var.f2.O(editable2);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ll9 ll9Var;
        ml9 ml9Var = this.a;
        if (!ml9Var.j2 && (ll9Var = ml9Var.f2) != null) {
            ll9Var.p(i2, i3);
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ml9 ml9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            ml9Var.z2 = SystemClock.uptimeMillis();
        }
        boolean z = true;
        ml9Var.w2 = true;
        ml9Var.O();
        if (ml9Var.length() != 0) {
            z = false;
        }
        ml9Var.setLongClickable(z);
    }
}
