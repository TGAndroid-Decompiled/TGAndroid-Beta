package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class gg9 extends iv3 {
    public final hg9 F;

    public gg9(hg9 hg9Var, Context context, ysb ysbVar) {
        super(context, "", true, false, 1024, ysbVar);
        this.F = hg9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        hg9 hg9Var = this.F;
        o51 o51Var = hg9Var.s;
        if (o51Var != null) {
            if (!hg9Var.d.optional && TextUtils.isEmpty(hg9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            o51Var.setEnabled(z);
        }
    }
}
