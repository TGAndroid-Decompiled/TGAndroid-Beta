package defpackage;

import android.content.Context;
public final class f5a extends l5b {
    public final h4a K3;

    public f5a(h4a h4aVar, Context context, int i, wue wueVar) {
        super(i, wueVar, context);
        this.K3 = h4aVar;
    }

    @Override
    public final boolean K1() {
        if (!a3i.e(16388) && this.K3.J.d0 != 4) {
            return false;
        }
        return true;
    }

    @Override
    public final void Q1(int i) {
        super.Q1(i);
        this.K3.d(false);
    }
}
