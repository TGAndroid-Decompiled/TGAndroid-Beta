package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class k65 implements TextWatcher {
    public final l65 a;

    public k65(l65 l65Var) {
        this.a = l65Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        jk j;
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
        l65 l65Var = this.a;
        if (!z) {
            j = jk.i(editable.toString(), l65Var.z1.a);
        } else {
            j = jk.j(0L, l65Var.z1.a);
        }
        l65Var.y0(j, false, false, true);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
