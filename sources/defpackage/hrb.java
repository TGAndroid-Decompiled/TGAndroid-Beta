package defpackage;

import android.content.Context;
public final class hrb extends jm5 {
    public final jo r;

    public hrb(Context context, k0c k0cVar) {
        super(context, k0cVar);
        int i;
        jo joVar = new jo(context, true, true, true);
        this.r = joVar;
        joVar.b(0.45f, 240L, a73.h);
        if (wi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        joVar.setGravity(i);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTypeface(bm.o());
        r1c.U(joVar, p0c.F6, k0cVar);
        addView(joVar, n6f.d(-2, 24.0f, (wi6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        r1c.h(p0c.b5, k0cVar, this);
    }
}
