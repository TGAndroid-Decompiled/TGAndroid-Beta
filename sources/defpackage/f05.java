package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class f05 implements TextWatcher {
    public final g05 a;

    public f05(g05 g05Var) {
        this.a = g05Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        wj j;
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
        g05 g05Var = this.a;
        if (!z) {
            j = wj.i(editable.toString(), g05Var.w1.a);
        } else {
            j = wj.j(0L, g05Var.w1.a);
        }
        g05Var.z0(j, false, false, true);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
