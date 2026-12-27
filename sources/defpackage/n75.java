package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class n75 implements TextWatcher {
    public final o75 a;

    public n75(o75 o75Var) {
        this.a = o75Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        hl j;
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
        o75 o75Var = this.a;
        if (!z) {
            j = hl.i(editable.toString(), o75Var.z1.a);
        } else {
            j = hl.j(0L, o75Var.z1.a);
        }
        o75Var.A0(j, false, false, true);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
