package defpackage;

import android.content.Context;
public final class tjb extends li5 {
    public final hn r;

    public tjb(Context context, vsb vsbVar) {
        super(context, vsbVar);
        int i;
        hn hnVar = new hn(context, true, true, true);
        this.r = hnVar;
        hnVar.b(0.45f, 240L, q53.h);
        if (ue6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        hnVar.setGravity(i);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTypeface(gl.o());
        xtb.U(hnVar, zsb.L6, vsbVar);
        addView(hnVar, rxe.d(-2, 24.0f, (ue6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        xtb.h(zsb.h5, vsbVar, this);
    }
}
