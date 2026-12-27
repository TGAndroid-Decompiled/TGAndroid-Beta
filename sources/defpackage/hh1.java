package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class hh1 extends q04 {
    public final byte I = 0;
    public final Object J;

    public hh1(ys9 ys9Var, Context context, krd krdVar) {
        super(context, "", true, false, 1024, krdVar);
        this.J = ys9Var;
    }

    @Override
    public final void b(Editable editable) {
        hh1 hh1Var;
        byte b = this.I;
        boolean z = true;
        Object obj = this.J;
        switch (b) {
            case 0:
                ih1 ih1Var = (ih1) obj;
                q4b q4bVar = ih1Var.c;
                if (q4bVar != null && (hh1Var = ih1Var.a) != null) {
                    q4bVar.a(!TextUtils.isEmpty(hh1Var.getText()), true);
                    return;
                }
                return;
            default:
                ys9 ys9Var = (ys9) obj;
                z71 z71Var = ys9Var.s;
                if (z71Var != null) {
                    if (!ys9Var.d.optional && TextUtils.isEmpty(ys9Var.n.getText())) {
                        z = false;
                    }
                    z71Var.setEnabled(z);
                    return;
                }
                return;
        }
    }

    public hh1(ih1 ih1Var, Context context, String str, krd krdVar) {
        super(context, str, false, false, -1, krdVar);
        this.J = ih1Var;
    }
}
