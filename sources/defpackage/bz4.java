package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class bz4 implements TextWatcher {
    public final cz4 a;

    public bz4(cz4 cz4Var) {
        this.a = cz4Var;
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
        cz4 cz4Var = this.a;
        if (!z) {
            j = nj.i(editable.toString(), cz4Var.w1.a);
        } else {
            j = nj.j(0L, cz4Var.w1.a);
        }
        cz4Var.z0(j, false, false, true);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
