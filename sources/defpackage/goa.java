package defpackage;

import android.content.Context;
import android.view.View;
public final class goa extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    public static kic i(mu6 mu6Var, dnc dncVar) {
        kic M = kic.M(goa.class);
        M.H = mu6Var;
        M.I = dncVar;
        return M;
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        hoa hoaVar = (hoa) view;
        Object obj = kicVar.H;
        if (obj instanceof db7) {
            hoaVar.f((db7) obj, z);
        } else if (obj instanceof mu6) {
            mu6 mu6Var = (mu6) obj;
            hoaVar.setTag(mu6Var);
            hoaVar.f(mu6Var.e, z);
        }
        Object obj2 = kicVar.I;
        if (obj2 instanceof dnc) {
            hoaVar.setNeedPlayMessageListener((dnc) obj2);
        }
        hoaVar.e(kicVar.e, false);
    }

    @Override
    public final boolean c(kic kicVar, kic kicVar2) {
        if (kicVar.d == kicVar2.d && kicVar.H == kicVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        hoa hoaVar = new hoa(0, cybVar, context);
        hoaVar.setCheckForButtonPress(true);
        return hoaVar;
    }

    @Override
    public final boolean e(kic kicVar, kic kicVar2) {
        if (kicVar.d == kicVar2.d && kicVar.H == kicVar2.H) {
            return true;
        }
        return false;
    }
}
