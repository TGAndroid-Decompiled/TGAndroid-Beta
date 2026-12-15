package defpackage;

import android.content.Context;
public final class aj4 extends tl5 {
    public final mj r;

    public aj4(Context context, rxb rxbVar) {
        super(context);
        int i;
        mj mjVar = new mj(context, true, true, true, (byte) 1);
        this.r = mjVar;
        if (fi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        mjVar.setGravity(i);
        xyb.U(mjVar, vxb.F6, rxbVar);
        mjVar.setTextSize(bm.O(15.0f));
        addView(mjVar, x2f.d(-1, 18.0f, (fi6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        h9f.b(mjVar, 0.04f, 1.2f);
    }
}
