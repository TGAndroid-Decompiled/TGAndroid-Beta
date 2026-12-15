package defpackage;

import android.content.Context;
import android.view.View;
public final class fla extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        Object obj = zhcVar.H;
        if (obj instanceof f19) {
            f19 f19Var = (f19) obj;
            ((hla) view).b(zhcVar.m, f19Var.d, f19Var.e, z);
        } else if (obj instanceof ui7) {
            ((hla) view).a(zhcVar.m, ((ui7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new hla(context);
    }
}
