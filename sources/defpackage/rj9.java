package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class rj9 extends lw3 {
    public final sj9 F;

    public rj9(sj9 sj9Var, Context context, iwb iwbVar) {
        super(context, "", true, false, 1024, iwbVar);
        this.F = sj9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        sj9 sj9Var = this.F;
        l61 l61Var = sj9Var.s;
        if (l61Var != null) {
            if (!sj9Var.d.optional && TextUtils.isEmpty(sj9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            l61Var.setEnabled(z);
        }
    }
}
