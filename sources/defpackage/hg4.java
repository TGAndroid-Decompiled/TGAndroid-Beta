package defpackage;

import android.content.Context;
public final class hg4 extends fh5 {
    public final sj r;

    public hg4(Context context, wqb wqbVar) {
        super(context);
        int i;
        sj sjVar = new sj(context, true, true, true, (byte) 1);
        this.r = sjVar;
        if (nd6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        sjVar.setGravity(i);
        asb.U(sjVar, brb.L6, wqbVar);
        sjVar.setTextSize(hm.N(15.0f));
        addView(sjVar, dve.d(-1, 18.0f, (nd6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        s1f.b(sjVar, 0.04f, 1.2f);
    }
}
