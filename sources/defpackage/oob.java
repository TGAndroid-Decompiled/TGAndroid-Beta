package defpackage;

import android.content.Context;
public final class oob extends tl5 {
    public final jo r;

    public oob(Context context, rxb rxbVar) {
        super(context, rxbVar);
        int i;
        jo joVar = new jo(context, true, true, true);
        this.r = joVar;
        joVar.b(0.45f, 240L, f73.h);
        if (fi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        joVar.setGravity(i);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTypeface(bm.o());
        xyb.U(joVar, vxb.F6, rxbVar);
        addView(joVar, x2f.d(-2, 24.0f, (fi6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        xyb.h(vxb.b5, rxbVar, this);
    }
}
