package defpackage;

import android.content.Context;
import android.view.View;
public final class ag6 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ((bg6) view).set((gg6) iicVar.H);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        bg6 bg6Var = new bg6(i, context, false);
        bg6Var.setLayoutParams(new rg9(-2, -2));
        return bg6Var;
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        if (iicVar.H == iicVar2.H) {
            return true;
        }
        return false;
    }
}
