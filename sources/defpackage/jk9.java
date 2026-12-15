package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class jk9 extends xw3 {
    public final kk9 F;

    public jk9(kk9 kk9Var, Context context, rxb rxbVar) {
        super(context, "", true, false, 1024, rxbVar);
        this.F = kk9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        kk9 kk9Var = this.F;
        o61 o61Var = kk9Var.s;
        if (o61Var != null) {
            if (!kk9Var.d.optional && TextUtils.isEmpty(kk9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            o61Var.setEnabled(z);
        }
    }
}
