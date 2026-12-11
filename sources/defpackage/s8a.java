package defpackage;

import android.content.Context;
public final class s8a extends abb {
    public final v7a I3;

    public s8a(v7a v7aVar, Context context, int i, ewb ewbVar) {
        super(i, ewbVar, context);
        this.I3 = v7aVar;
    }

    @Override
    public final boolean I1() {
        if (!ae6.e(16388) && this.I3.G.a0 != 4) {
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
