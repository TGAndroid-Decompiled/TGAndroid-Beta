package defpackage;

import android.content.Context;
public final class ag4 extends kg5 {
    public final ri r;

    public ag4(Context context, kqb kqbVar) {
        super(context);
        int i;
        ri riVar = new ri(context, true, true, true, (byte) 1);
        this.r = riVar;
        if (sc6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        riVar.setGravity(i);
        nrb.U(riVar, pqb.L6, kqbVar);
        riVar.setTextSize(gl.O(15.0f));
        addView(riVar, que.d(-1, 18.0f, (sc6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        g1f.b(riVar, 0.04f, 1.2f);
    }
}
