package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class vd9 extends ju3 {
    public final wd9 F;

    public vd9(wd9 wd9Var, Context context, kqb kqbVar) {
        super(context, "", true, false, 1024, kqbVar);
        this.F = wd9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        wd9 wd9Var = this.F;
        d51 d51Var = wd9Var.s;
        if (d51Var != null) {
            if (!wd9Var.d.optional && TextUtils.isEmpty(wd9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            d51Var.setEnabled(z);
        }
    }
}
