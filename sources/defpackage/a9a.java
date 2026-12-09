package defpackage;

import android.content.Context;
public final class a9a extends ebb {
    public final c8a I3;

    public a9a(c8a c8aVar, Context context, int i, iwb iwbVar) {
        super(i, iwbVar, context);
        this.I3 = c8aVar;
    }

    @Override
    public final boolean I1() {
        if (!be6.e(16388) && this.I3.G.a0 != 4) {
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
