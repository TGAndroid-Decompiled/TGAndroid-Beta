package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class mi9 extends hw3 {
    public final ni9 F;

    public mi9(ni9 ni9Var, Context context, nvb nvbVar) {
        super(context, "", true, false, 1024, nvbVar);
        this.F = ni9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        ni9 ni9Var = this.F;
        g61 g61Var = ni9Var.s;
        if (g61Var != null) {
            if (!ni9Var.d.optional && TextUtils.isEmpty(ni9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            g61Var.setEnabled(z);
        }
    }
}
