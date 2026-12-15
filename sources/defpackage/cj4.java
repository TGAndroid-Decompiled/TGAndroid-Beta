package defpackage;

import android.content.Context;
public final class cj4 extends vl5 {
    public final mj r;

    public cj4(Context context, yxb yxbVar) {
        super(context);
        int i;
        mj mjVar = new mj(context, true, true, true, (byte) 1);
        this.r = mjVar;
        if (hi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        mjVar.setGravity(i);
        ezb.U(mjVar, cyb.F6, yxbVar);
        mjVar.setTextSize(bm.O(15.0f));
        addView(mjVar, h3f.d(-1, 18.0f, (hi6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        r9f.b(mjVar, 0.04f, 1.2f);
    }
}
