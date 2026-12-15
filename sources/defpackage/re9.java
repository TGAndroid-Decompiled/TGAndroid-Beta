package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class re9 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        nc7 nc7Var = (nc7) view;
        nc7Var.a((TLObject) kicVar.H, kicVar.A, true);
        nc7Var.setOnClickListener(kicVar.E);
    }

    @Override
    public final boolean c(kic kicVar, kic kicVar2) {
        if (kicVar.C == kicVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        nc7 nc7Var = new nc7(context);
        nc7Var.setBackground(gyb.K0(false));
        return nc7Var;
    }

    @Override
    public final boolean e(kic kicVar, kic kicVar2) {
        if (kicVar.C == kicVar2.C) {
            return true;
        }
        return false;
    }
}
