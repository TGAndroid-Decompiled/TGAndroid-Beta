package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class bi9 extends dw3 {
    public final ci9 F;

    public bi9(ci9 ci9Var, Context context, hvb hvbVar) {
        super(context, "", true, false, 1024, hvbVar);
        this.F = ci9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        ci9 ci9Var = this.F;
        b61 b61Var = ci9Var.s;
        if (b61Var != null) {
            if (!ci9Var.d.optional && TextUtils.isEmpty(ci9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            b61Var.setEnabled(z);
        }
    }
}
