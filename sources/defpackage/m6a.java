package defpackage;

import android.content.Context;
public final class m6a extends n8b {
    public final p5a H3;

    public m6a(p5a p5aVar, Context context, int i, stb stbVar) {
        super(i, stbVar, context);
        this.H3 = p5aVar;
    }

    @Override
    public final boolean I1() {
        if (!gc6.e(16388) && this.H3.G.a0 != 4) {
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
