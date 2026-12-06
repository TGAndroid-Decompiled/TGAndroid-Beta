package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class l05 implements TextWatcher {
    public final m05 a;

    public l05(m05 m05Var) {
        this.a = m05Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        ck j;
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
        m05 m05Var = this.a;
        if (!z) {
            j = ck.i(editable.toString(), m05Var.w1.a);
        } else {
            j = ck.j(0L, m05Var.w1.a);
        }
        m05Var.z0(j, false, false, true);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
