package defpackage;

import android.content.Context;
public final class f8a extends jab {
    public final i7a I3;

    public f8a(i7a i7aVar, Context context, int i, nvb nvbVar) {
        super(i, nvbVar, context);
        this.I3 = i7aVar;
    }

    @Override
    public final boolean I1() {
        if (!wc6.e(16388) && this.I3.G.a0 != 4) {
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
