package defpackage;

import android.content.Context;
public final class pi4 extends zk5 {
    public final mj r;

    public pi4(Context context, iwb iwbVar) {
        super(context);
        int i;
        mj mjVar = new mj(context, true, true, true, (byte) 1);
        this.r = mjVar;
        if (kh6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        mjVar.setGravity(i);
        lxb.U(mjVar, nwb.L6, iwbVar);
        mjVar.setTextSize(bm.O(15.0f));
        addView(mjVar, k1f.d(-1, 18.0f, (kh6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        w7f.b(mjVar, 0.04f, 1.2f);
    }
}
