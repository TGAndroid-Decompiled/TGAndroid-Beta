package defpackage;

import android.content.Context;
import android.view.View;
public final class nd4 extends yqc {
    static {
        yqc.h(new yqc());
    }

    public static zqc i(String str, CharSequence charSequence, int i) {
        zqc M = zqc.M(nd4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ((od4) view).a(zqcVar.A, zqcVar.m, zqcVar.n);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new od4(0, f6cVar, context);
    }
}
