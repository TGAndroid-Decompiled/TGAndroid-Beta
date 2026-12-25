package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class q75 implements TextWatcher {
    public final r75 a;

    public q75(r75 r75Var) {
        this.a = r75Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        jl j;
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
        r75 r75Var = this.a;
        if (!z) {
            j = jl.i(editable.toString(), r75Var.z1.a);
        } else {
            j = jl.j(0L, r75Var.z1.a);
        }
        r75Var.A0(j, false, false, true);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
