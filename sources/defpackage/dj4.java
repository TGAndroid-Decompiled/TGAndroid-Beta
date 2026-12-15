package defpackage;

import android.content.Context;
public final class dj4 extends yl5 {
    public final mj r;

    public dj4(Context context, cyb cybVar) {
        super(context);
        int i;
        mj mjVar = new mj(context, true, true, true, (byte) 1);
        this.r = mjVar;
        if (ki6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        mjVar.setGravity(i);
        izb.U(mjVar, gyb.F6, cybVar);
        mjVar.setTextSize(bm.O(15.0f));
        addView(mjVar, l3f.d(-1, 18.0f, (ki6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        v9f.b(mjVar, 0.04f, 1.2f);
    }
}
