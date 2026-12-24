package defpackage;

import android.content.Context;
public final class bj4 extends jm5 {
    public final mj r;

    public bj4(Context context, k0c k0cVar) {
        super(context);
        int i;
        mj mjVar = new mj(context, true, true, true, (byte) 1);
        this.r = mjVar;
        if (wi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        mjVar.setGravity(i);
        r1c.U(mjVar, p0c.F6, k0cVar);
        mjVar.setTextSize(bm.O(15.0f));
        addView(mjVar, o6f.d(-1, 18.0f, (wi6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        cdf.b(mjVar, 0.04f, 1.2f);
    }
}
