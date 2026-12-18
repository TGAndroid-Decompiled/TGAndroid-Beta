package defpackage;

import android.content.Context;
import android.view.View;
public final class gl6 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ((hl6) view).set((ml6) zqcVar.H);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        hl6 hl6Var = new hl6(i, context, false);
        hl6Var.setLayoutParams(new on9(-2, -2));
        return hl6Var;
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.H == zqcVar2.H) {
            return true;
        }
        return false;
    }
}
