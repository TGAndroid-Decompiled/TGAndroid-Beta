package defpackage;

import android.content.Context;
public final class qn4 extends or5 {
    public final mk r;

    public qn4(Context context, krd krdVar) {
        super(context);
        int i;
        mk mkVar = new mk(context, true, true, true, (byte) 1);
        this.r = mkVar;
        if (qo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        mkVar.setGravity(i);
        qsd.U(mkVar, ord.F6, krdVar);
        mkVar.setTextSize(an.O(15.0f));
        addView(mkVar, tzg.d(-1, 18.0f, (qo6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        m6h.b(mkVar, 0.04f, 1.2f);
    }
}
