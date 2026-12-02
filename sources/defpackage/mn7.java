package defpackage;

import android.content.Context;
import android.view.View;
public final class mn7 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        nn7 nn7Var = (nn7) view;
        nn7Var.a(cecVar.d, cecVar.A, (wdb) cecVar.H);
        nn7Var.b(cecVar.e, false);
        boolean z2 = cecVar.f;
        if (nn7Var.h != z2) {
            nn7Var.h = z2;
            nn7Var.G.a(z2);
            nn7Var.invalidate();
        }
        nn7Var.setOnCheckboxClick(cecVar.E);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new nn7(context, stbVar);
    }
}
