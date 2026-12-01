package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class cz4 implements TextWatcher {
    public final dz4 a;

    public cz4(dz4 dz4Var) {
        this.a = dz4Var;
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
        dz4 dz4Var = this.a;
        if (!z) {
            j = nj.i(editable.toString(), dz4Var.w1.a);
        } else {
            j = nj.j(0L, dz4Var.w1.a);
        }
        dz4Var.z0(j, false, false, true);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
