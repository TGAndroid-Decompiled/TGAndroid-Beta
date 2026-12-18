package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class mr9 extends nz3 {
    public final nr9 I;

    public mr9(nr9 nr9Var, Context context, f6c f6cVar) {
        super(context, "", true, false, 1024, f6cVar);
        this.I = nr9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        nr9 nr9Var = this.I;
        f71 f71Var = nr9Var.s;
        if (f71Var != null) {
            if (!nr9Var.d.optional && TextUtils.isEmpty(nr9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            f71Var.setEnabled(z);
        }
    }
}
