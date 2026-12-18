package defpackage;

import android.content.Context;
import android.view.View;
public final class fp2 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        gp2 gp2Var = new gp2(context, f6cVar, (byte) 0);
        gp2Var.setIsSingleCell(true);
        gp2Var.setViewType(35);
        return gp2Var;
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.d == zqcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
