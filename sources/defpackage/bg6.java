package defpackage;

import android.content.Context;
import android.view.View;
public final class bg6 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((cg6) view).set((eg6) zhcVar.H);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new cg6(context);
    }

    @Override
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.H == zhcVar2.H) {
            return true;
        }
        return false;
    }
}
