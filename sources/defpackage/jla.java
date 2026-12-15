package defpackage;

import android.content.Context;
import android.view.View;
public final class jla extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        Object obj = iicVar.H;
        if (obj instanceof j19) {
            j19 j19Var = (j19) obj;
            ((lla) view).b(iicVar.m, j19Var.d, j19Var.e, z);
        } else if (obj instanceof yi7) {
            ((lla) view).a(iicVar.m, ((yi7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new lla(context);
    }
}
