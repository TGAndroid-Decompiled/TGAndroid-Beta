package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class mk9 extends zw3 {
    public final nk9 F;

    public mk9(nk9 nk9Var, Context context, yxb yxbVar) {
        super(context, "", true, false, 1024, yxbVar);
        this.F = nk9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        nk9 nk9Var = this.F;
        o61 o61Var = nk9Var.s;
        if (o61Var != null) {
            if (!nk9Var.d.optional && TextUtils.isEmpty(nk9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            o61Var.setEnabled(z);
        }
    }
}
