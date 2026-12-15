package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class pk9 extends ax3 {
    public final qk9 F;

    public pk9(qk9 qk9Var, Context context, cyb cybVar) {
        super(context, "", true, false, 1024, cybVar);
        this.F = qk9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        qk9 qk9Var = this.F;
        o61 o61Var = qk9Var.s;
        if (o61Var != null) {
            if (!qk9Var.d.optional && TextUtils.isEmpty(qk9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            o61Var.setEnabled(z);
        }
    }
}
