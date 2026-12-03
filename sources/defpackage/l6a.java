package defpackage;

import android.content.Context;
public final class l6a extends m8b {
    public final o5a H3;

    public l6a(o5a o5aVar, Context context, int i, rtb rtbVar) {
        super(i, rtbVar, context);
        this.H3 = o5aVar;
    }

    @Override
    public final boolean I1() {
        if (!fc6.e(16388) && this.H3.G.a0 != 4) {
            return false;
        }
        return true;
    }

    @Override
    public final void O1(int i) {
        super.O1(i);
        this.H3.d(false);
    }
}
