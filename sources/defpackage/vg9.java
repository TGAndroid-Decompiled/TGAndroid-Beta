package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class vg9 extends bw3 {
    public final wg9 F;

    public vg9(wg9 wg9Var, Context context, rtb rtbVar) {
        super(context, "", true, false, 1024, rtbVar);
        this.F = wg9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        wg9 wg9Var = this.F;
        a61 a61Var = wg9Var.s;
        if (a61Var != null) {
            if (!wg9Var.d.optional && TextUtils.isEmpty(wg9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            a61Var.setEnabled(z);
        }
    }
}
