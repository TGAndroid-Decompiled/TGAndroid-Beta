package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class gy4 implements TextWatcher {
    public final hy4 a;

    public gy4(hy4 hy4Var) {
        this.a = hy4Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        ok j;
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
        hy4 hy4Var = this.a;
        if (!z) {
            j = ok.i(editable.toString(), hy4Var.A1.a);
        } else {
            j = ok.j(0L, hy4Var.A1.a);
        }
        hy4Var.F0(j, false, false, true);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
