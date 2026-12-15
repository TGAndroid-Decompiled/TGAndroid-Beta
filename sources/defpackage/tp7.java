package defpackage;

import android.content.Context;
import android.view.View;
public final class tp7 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        up7 up7Var = (up7) view;
        up7Var.a(zhcVar.d, zhcVar.A, (whb) zhcVar.H);
        up7Var.b(zhcVar.e, false);
        boolean z2 = zhcVar.f;
        if (up7Var.h != z2) {
            up7Var.h = z2;
            up7Var.G.a(z2);
            up7Var.invalidate();
        }
        up7Var.setOnCheckboxClick(zhcVar.E);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new up7(context, rxbVar);
    }
}
