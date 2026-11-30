package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class fy4 implements TextWatcher {
    public final gy4 a;

    public fy4(gy4 gy4Var) {
        this.a = gy4Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        oj j;
        String obj;
        int indexOf;
        if (editable != null && !editable.toString().isEmpty() && !".".equals(editable.toString())) {
            z = false;
        } else {
            z = true;
        }
        if (!z && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
            editable.delete(indexOf + 3, obj.length());
        }
        gy4 gy4Var = this.a;
        if (!z) {
            j = oj.i(editable.toString(), gy4Var.A1.a);
        } else {
            j = oj.j(0L, gy4Var.A1.a);
        }
        gy4Var.F0(j, false, false, true);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
