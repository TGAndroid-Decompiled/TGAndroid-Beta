package defpackage;

import android.content.Context;
import android.view.View;
public final class oha extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        Object obj = becVar.H;
        if (obj instanceof nx8) {
            nx8 nx8Var = (nx8) obj;
            ((qha) view).b(becVar.m, nx8Var.d, nx8Var.e, z);
        } else if (obj instanceof lg7) {
            ((qha) view).a(becVar.m, ((lg7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new qha(context);
    }
}
