package defpackage;

import android.content.Context;
public final class u7a extends aab {
    public final x6a H3;

    public u7a(x6a x6aVar, Context context, int i, hvb hvbVar) {
        super(i, hvbVar, context);
        this.H3 = x6aVar;
    }

    @Override
    public final boolean H1() {
        if (!rc6.e(16388) && this.H3.G.a0 != 4) {
            return false;
        }
        return true;
    }

    @Override
    public final void N1(int i) {
        super.N1(i);
        this.H3.d(false);
    }
}
