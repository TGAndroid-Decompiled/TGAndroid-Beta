package defpackage;

import android.content.Context;
import android.view.View;
public final class vfa extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        Object obj = accVar.H;
        if (obj instanceof tv8) {
            tv8 tv8Var = (tv8) obj;
            ((xfa) view).b(accVar.m, tv8Var.d, tv8Var.e, z);
        } else if (obj instanceof re7) {
            ((xfa) view).a(accVar.m, ((re7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new xfa(context);
    }
}
