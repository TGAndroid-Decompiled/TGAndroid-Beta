package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class kx4 implements TextWatcher {
    public final lx4 a;

    public kx4(lx4 lx4Var) {
        this.a = lx4Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        nj j;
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
        lx4 lx4Var = this.a;
        if (!z) {
            j = nj.i(editable.toString(), lx4Var.A1.a);
        } else {
            j = nj.j(0L, lx4Var.A1.a);
        }
        lx4Var.F0(j, false, false, true);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
