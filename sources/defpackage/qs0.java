package defpackage;

import android.content.Context;
import android.view.View;
public final class qs0 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        rs0 rs0Var = (rs0) view;
        zec zecVar = (zec) gicVar.H;
        rs0Var.a.setText(zecVar.b);
        rs0Var.b.setText(zecVar.c);
        if (rs0Var.c != z) {
            rs0Var.invalidate();
        }
        rs0Var.c = z;
        rs0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new rs0(context);
    }
}
