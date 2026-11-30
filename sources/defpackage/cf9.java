package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class cf9 extends nu3 {
    public final df9 F;

    public cf9(df9 df9Var, Context context, trb trbVar) {
        super(context, "", true, false, 1024, trbVar);
        this.F = df9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        df9 df9Var = this.F;
        d51 d51Var = df9Var.s;
        if (d51Var != null) {
            if (!df9Var.d.optional && TextUtils.isEmpty(df9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            d51Var.setEnabled(z);
        }
    }
}
