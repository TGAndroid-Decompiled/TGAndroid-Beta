package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class km9 extends bx3 {
    public final lm9 F;

    public km9(lm9 lm9Var, Context context, k0c k0cVar) {
        super(context, "", true, false, 1024, k0cVar);
        this.F = lm9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        lm9 lm9Var = this.F;
        l61 l61Var = lm9Var.s;
        if (l61Var != null) {
            if (!lm9Var.d.optional && TextUtils.isEmpty(lm9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            l61Var.setEnabled(z);
        }
    }
}
