package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class f25 implements TextWatcher {
    public final g25 a;

    public f25(g25 g25Var) {
        this.a = g25Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        ik j;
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
        g25 g25Var = this.a;
        if (!z) {
            j = ik.i(editable.toString(), g25Var.w1.a);
        } else {
            j = ik.j(0L, g25Var.w1.a);
        }
        g25Var.z0(j, false, false, true);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
