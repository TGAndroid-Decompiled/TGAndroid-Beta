package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class an9 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ej7 ej7Var = (ej7) view;
        ej7Var.a((TLObject) lceVar.H, lceVar.A, true);
        ej7Var.setOnClickListener(lceVar.E);
    }

    @Override
    public final boolean c(lce lceVar, lce lceVar2) {
        if (lceVar.C == lceVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        ej7 ej7Var = new ej7(context);
        ej7Var.setBackground(ord.L0(false));
        return ej7Var;
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        if (lceVar.C == lceVar2.C) {
            return true;
        }
        return false;
    }
}
