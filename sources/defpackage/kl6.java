package defpackage;

import android.content.Context;
import android.view.View;
public final class kl6 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ((ll6) view).set((nl6) zqcVar.H);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new ll6(context);
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.H == zqcVar2.H) {
            return true;
        }
        return false;
    }
}
