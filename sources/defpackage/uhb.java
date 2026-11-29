package defpackage;

import android.content.Context;
public final class uhb extends fh5 {
    public final jo r;

    public uhb(Context context, wqb wqbVar) {
        super(context, wqbVar);
        int i;
        jo joVar = new jo(context, true, true, true);
        this.r = joVar;
        joVar.b(0.45f, 240L, r53.h);
        if (nd6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        joVar.setGravity(i);
        joVar.setTextSize(hm.L(15.0f));
        joVar.setTypeface(hm.o());
        asb.U(joVar, brb.L6, wqbVar);
        addView(joVar, dve.d(-2, 24.0f, (nd6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        asb.h(brb.h5, wqbVar, this);
    }
}
