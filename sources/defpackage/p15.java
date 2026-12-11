package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class p15 implements TextWatcher {
    public final q15 a;

    public p15(q15 q15Var) {
        this.a = q15Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        hk j;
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
        q15 q15Var = this.a;
        if (!z) {
            j = hk.i(editable.toString(), q15Var.w1.a);
        } else {
            j = hk.j(0L, q15Var.w1.a);
        }
        q15Var.z0(j, false, false, true);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
