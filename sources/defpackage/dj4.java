package defpackage;

import android.content.Context;
public final class dj4 extends wl5 {
    public final mj r;

    public dj4(Context context, ayb aybVar) {
        super(context);
        int i;
        mj mjVar = new mj(context, true, true, true, (byte) 1);
        this.r = mjVar;
        if (ii6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        mjVar.setGravity(i);
        gzb.U(mjVar, eyb.F6, aybVar);
        mjVar.setTextSize(bm.O(15.0f));
        addView(mjVar, j3f.d(-1, 18.0f, (ii6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        t9f.b(mjVar, 0.04f, 1.2f);
    }
}
