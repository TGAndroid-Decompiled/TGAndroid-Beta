package defpackage;

import android.content.Context;
import android.view.View;
public final class uka extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ((vka) view).set(iicVar.A);
    }

    @Override
    public final boolean c(iic iicVar, iic iicVar2) {
        if (iicVar.A == iicVar2.A) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new vka(context, aybVar);
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        if (iicVar.d == iicVar2.d) {
            return true;
        }
        return false;
    }
}
