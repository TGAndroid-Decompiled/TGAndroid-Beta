package defpackage;

import android.content.Context;
import android.view.View;
public final class eg6 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ((fg6) view).set((hg6) iicVar.H);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new fg6(context);
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        if (iicVar.H == iicVar2.H) {
            return true;
        }
        return false;
    }
}
