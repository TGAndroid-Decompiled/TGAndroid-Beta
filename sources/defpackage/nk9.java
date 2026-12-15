package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class nk9 extends ax3 {
    public final ok9 F;

    public nk9(ok9 ok9Var, Context context, ayb aybVar) {
        super(context, "", true, false, 1024, aybVar);
        this.F = ok9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        ok9 ok9Var = this.F;
        o61 o61Var = ok9Var.s;
        if (o61Var != null) {
            if (!ok9Var.d.optional && TextUtils.isEmpty(ok9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            o61Var.setEnabled(z);
        }
    }
}
