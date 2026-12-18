package defpackage;

import android.content.Context;
import android.view.View;
public final class e2a extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ((g2a) view).d((mm0) zqcVar.H, (d2a) zqcVar.I, zqcVar.s);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        g2a g2aVar = new g2a(context, f6cVar);
        g2aVar.setBackground(new qw9(j6c.u0(j6c.X5, f6cVar)));
        return g2aVar;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
