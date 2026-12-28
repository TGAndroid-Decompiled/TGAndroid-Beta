package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class m35 implements TextWatcher {
    public final n35 a;

    public m35(n35 n35Var) {
        this.a = n35Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        uk j;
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
        n35 n35Var = this.a;
        if (!z) {
            j = uk.i(editable.toString(), n35Var.z1.a);
        } else {
            j = uk.j(0L, n35Var.z1.a);
        }
        n35Var.A0(j, false, false, true);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
