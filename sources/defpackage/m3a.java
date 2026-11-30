package defpackage;

import android.content.Context;
public final class m3a extends i5b {
    public final p2a H3;

    public m3a(p2a p2aVar, Context context, int i, kqb kqbVar) {
        super(i, kqbVar, context);
        this.H3 = p2aVar;
    }

    @Override
    public final boolean E1() {
        if (!l96.e(16388) && this.H3.G.a0 != 4) {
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
