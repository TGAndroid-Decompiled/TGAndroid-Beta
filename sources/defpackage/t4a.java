package defpackage;

import android.content.Context;
public final class t4a extends o6b {
    public final w3a H3;

    public t4a(w3a w3aVar, Context context, int i, trb trbVar) {
        super(i, trbVar, context);
        this.H3 = w3aVar;
    }

    @Override
    public final boolean E1() {
        if (!oa6.e(16388) && this.H3.G.a0 != 4) {
            return false;
        }
        return true;
    }

    @Override
    public final void K1(int i) {
        super.K1(i);
        this.H3.d(false);
    }
}
