package defpackage;

import android.content.Context;
public final class vob extends vl5 {
    public final jo r;

    public vob(Context context, yxb yxbVar) {
        super(context, yxbVar);
        int i;
        jo joVar = new jo(context, true, true, true);
        this.r = joVar;
        joVar.b(0.45f, 240L, f73.h);
        if (hi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        joVar.setGravity(i);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTypeface(bm.o());
        ezb.U(joVar, cyb.F6, yxbVar);
        addView(joVar, h3f.d(-2, 24.0f, (hi6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        ezb.h(cyb.b5, yxbVar, this);
    }
}
