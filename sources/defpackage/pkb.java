package defpackage;

import android.content.Context;
public final class pkb extends fj5 {
    public final un r;

    public pkb(Context context, rtb rtbVar) {
        super(context, rtbVar);
        int i;
        un unVar = new un(context, true, true, true);
        this.r = unVar;
        unVar.b(0.45f, 240L, j63.h);
        if (of6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        unVar.setGravity(i);
        unVar.setTextSize(ol.M(15.0f));
        unVar.setTypeface(ol.o());
        uub.U(unVar, wtb.L6, rtbVar);
        addView(unVar, sye.d(-2, 24.0f, (of6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        uub.h(wtb.h5, rtbVar, this);
    }
}
