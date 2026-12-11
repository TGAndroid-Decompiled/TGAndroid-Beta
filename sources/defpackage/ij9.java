package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class ij9 extends jw3 {
    public final jj9 F;

    public ij9(jj9 jj9Var, Context context, ewb ewbVar) {
        super(context, "", true, false, 1024, ewbVar);
        this.F = jj9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        jj9 jj9Var = this.F;
        l61 l61Var = jj9Var.s;
        if (l61Var != null) {
            if (!jj9Var.d.optional && TextUtils.isEmpty(jj9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            l61Var.setEnabled(z);
        }
    }
}
