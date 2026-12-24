package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class t75 implements TextWatcher {
    public final u75 a;

    public t75(u75 u75Var) {
        this.a = u75Var;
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
        u75 u75Var = this.a;
        if (!z) {
            j = jl.i(editable.toString(), u75Var.z1.a);
        } else {
            j = jl.j(0L, u75Var.z1.a);
        }
        u75Var.A0(j, false, false, true);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
