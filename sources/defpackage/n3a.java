package defpackage;

import android.content.Context;
import android.view.View;
public final class n3a extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ((p3a) view).d((jn0) lceVar.H, (m3a) lceVar.I, lceVar.s);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        p3a p3aVar = new p3a(context, krdVar);
        p3aVar.setBackground(new by9(ord.u0(ord.X5, krdVar)));
        return p3aVar;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
