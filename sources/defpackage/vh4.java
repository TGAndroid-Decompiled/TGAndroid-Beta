package defpackage;

import android.content.Context;
public final class vh4 extends fj5 {
    public final zi r;

    public vh4(Context context, rtb rtbVar) {
        super(context);
        int i;
        zi ziVar = new zi(context, true, true, true, (byte) 1);
        this.r = ziVar;
        if (of6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        ziVar.setGravity(i);
        uub.U(ziVar, wtb.L6, rtbVar);
        ziVar.setTextSize(ol.O(15.0f));
        addView(ziVar, sye.d(-1, 18.0f, (of6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        d5f.b(ziVar, 0.04f, 1.2f);
    }
}
