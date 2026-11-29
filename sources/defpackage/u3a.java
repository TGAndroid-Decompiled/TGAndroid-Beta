package defpackage;

import android.content.Context;
public final class u3a extends p5b {
    public final x2a H3;

    public u3a(x2a x2aVar, Context context, int i, wqb wqbVar) {
        super(i, wqbVar, context);
        this.H3 = x2aVar;
    }

    @Override
    public final boolean D1() {
        if (!ga6.e(16388) && this.H3.G.a0 != 4) {
            return false;
        }
        return true;
    }

    @Override
    public final void J1(int i) {
        super.J1(i);
        this.H3.d(false);
    }
}
