package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class oe9 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        kc7 kc7Var = (kc7) view;
        kc7Var.a((TLObject) gicVar.H, gicVar.A, true);
        kc7Var.setOnClickListener(gicVar.E);
    }

    @Override
    public final boolean c(gic gicVar, gic gicVar2) {
        if (gicVar.C == gicVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        kc7 kc7Var = new kc7(context);
        kc7Var.setBackground(cyb.K0(false));
        return kc7Var;
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        if (gicVar.C == gicVar2.C) {
            return true;
        }
        return false;
    }
}
