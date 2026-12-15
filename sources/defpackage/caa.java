package defpackage;

import android.content.Context;
public final class caa extends tcb {
    public final f9a I3;

    public caa(f9a f9aVar, Context context, int i, cyb cybVar) {
        super(i, cybVar, context);
        this.I3 = f9aVar;
    }

    @Override
    public final boolean I1() {
        if (!bf6.e(16388) && this.I3.G.a0 != 4) {
            return false;
        }
        return true;
    }

    @Override
    public final void O1(int i) {
        super.O1(i);
        this.I3.d(false);
    }
}
