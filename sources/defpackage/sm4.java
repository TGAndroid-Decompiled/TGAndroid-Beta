package defpackage;

import android.content.Context;
public final class sm4 extends qq5 {
    public final nj r;

    public sm4(Context context, f6c f6cVar) {
        super(context);
        int i;
        nj njVar = new nj(context, true, true, true, (byte) 1);
        this.r = njVar;
        if (on6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        njVar.setGravity(i);
        m7c.U(njVar, j6c.F6, f6cVar);
        njVar.setTextSize(cm.O(15.0f));
        addView(njVar, zdf.d(-1, 18.0f, (on6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        nkf.b(njVar, 0.04f, 1.2f);
    }
}
