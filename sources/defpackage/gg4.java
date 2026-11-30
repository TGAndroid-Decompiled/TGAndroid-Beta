package defpackage;

import android.content.Context;
public final class gg4 extends oh5 {
    public final si r;

    public gg4(Context context, trb trbVar) {
        super(context);
        int i;
        si siVar = new si(context, true, true, true, (byte) 1);
        this.r = siVar;
        if (xd6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        siVar.setGravity(i);
        vsb.U(siVar, xrb.L6, trbVar);
        siVar.setTextSize(hl.O(15.0f));
        addView(siVar, rwe.d(-1, 18.0f, (xd6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        c3f.b(siVar, 0.04f, 1.2f);
    }
}
