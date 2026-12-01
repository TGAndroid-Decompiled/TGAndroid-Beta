package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class dg9 extends hv3 {
    public final eg9 F;

    public dg9(eg9 eg9Var, Context context, vsb vsbVar) {
        super(context, "", true, false, 1024, vsbVar);
        this.F = eg9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        eg9 eg9Var = this.F;
        o51 o51Var = eg9Var.s;
        if (o51Var != null) {
            if (!eg9Var.d.optional && TextUtils.isEmpty(eg9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            o51Var.setEnabled(z);
        }
    }
}
