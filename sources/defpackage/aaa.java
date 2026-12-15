package defpackage;

import android.content.Context;
public final class aaa extends rcb {
    public final d9a I3;

    public aaa(d9a d9aVar, Context context, int i, ayb aybVar) {
        super(i, aybVar, context);
        this.I3 = d9aVar;
    }

    @Override
    public final boolean I1() {
        if (!ze6.e(16388) && this.I3.G.a0 != 4) {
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
