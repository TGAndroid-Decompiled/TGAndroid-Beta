package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class fe9 extends iv3 {
    public final ge9 F;

    public fe9(ge9 ge9Var, Context context, wqb wqbVar) {
        super(context, "", true, false, 1024, wqbVar);
        this.F = ge9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        ge9 ge9Var = this.F;
        c61 c61Var = ge9Var.s;
        if (c61Var != null) {
            if (!ge9Var.d.optional && TextUtils.isEmpty(ge9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            c61Var.setEnabled(z);
        }
    }
}
