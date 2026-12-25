package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class es9 extends t04 {
    public final fs9 I;

    public es9(fs9 fs9Var, Context context, z6c z6cVar) {
        super(context, "", true, false, 1024, z6cVar);
        this.I = fs9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        fs9 fs9Var = this.I;
        d81 d81Var = fs9Var.s;
        if (d81Var != null) {
            if (!fs9Var.d.optional && TextUtils.isEmpty(fs9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            d81Var.setEnabled(z);
        }
    }
}
