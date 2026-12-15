package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class g25 implements TextWatcher {
    public final h25 a;

    public g25(h25 h25Var) {
        this.a = h25Var;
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
        h25 h25Var = this.a;
        if (!z) {
            j = ik.i(editable.toString(), h25Var.w1.a);
        } else {
            j = ik.j(0L, h25Var.w1.a);
        }
        h25Var.z0(j, false, false, true);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
