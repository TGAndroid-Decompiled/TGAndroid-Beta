package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class et9 extends v04 {
    public final ft9 I;

    public et9(ft9 ft9Var, Context context, h8c h8cVar) {
        super(context, "", true, false, 1024, h8cVar);
        this.I = ft9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        ft9 ft9Var = this.I;
        f81 f81Var = ft9Var.s;
        if (f81Var != null) {
            if (!ft9Var.d.optional && TextUtils.isEmpty(ft9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            f81Var.setEnabled(z);
        }
    }
}
