package defpackage;

import android.content.Context;
public final class apb extends yl5 {
    public final jo r;

    public apb(Context context, cyb cybVar) {
        super(context, cybVar);
        int i;
        jo joVar = new jo(context, true, true, true);
        this.r = joVar;
        joVar.b(0.45f, 240L, f73.h);
        if (ki6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        joVar.setGravity(i);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTypeface(bm.o());
        izb.U(joVar, gyb.F6, cybVar);
        addView(joVar, l3f.d(-2, 24.0f, (ki6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        izb.h(gyb.b5, cybVar, this);
    }
}
