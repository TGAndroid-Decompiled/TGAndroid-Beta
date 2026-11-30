package defpackage;

import android.content.Context;
public final class khb extends kg5 {
    public final hn r;

    public khb(Context context, kqb kqbVar) {
        super(context, kqbVar);
        int i;
        hn hnVar = new hn(context, true, true, true);
        this.r = hnVar;
        hnVar.b(0.45f, 240L, t43.h);
        if (sc6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        hnVar.setGravity(i);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTypeface(gl.o());
        nrb.U(hnVar, pqb.L6, kqbVar);
        addView(hnVar, que.d(-2, 24.0f, (sc6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        nrb.h(pqb.h5, kqbVar, this);
    }
}
