package defpackage;

import android.content.Context;
public final class hi4 extends pj5 {
    public final aj r;

    public hi4(Context context, hvb hvbVar) {
        super(context);
        int i;
        aj ajVar = new aj(context, true, true, true, (byte) 1);
        this.r = ajVar;
        if (ag6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        ajVar.setGravity(i);
        jwb.U(ajVar, lvb.L6, hvbVar);
        ajVar.setTextSize(pl.O(15.0f));
        addView(ajVar, j0f.d(-1, 18.0f, (ag6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        x6f.b(ajVar, 0.04f, 1.2f);
    }
}
