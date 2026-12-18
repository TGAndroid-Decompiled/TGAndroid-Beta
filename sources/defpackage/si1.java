package defpackage;

import android.content.Context;
public final class si1 extends qq5 {
    public final mi6 r;

    public si1(Context context, f6c f6cVar) {
        super(context, f6cVar);
        int i;
        mi6 mi6Var = new mi6(context, f6cVar);
        this.r = mi6Var;
        mi6Var.setTextSize(1, 14.0f);
        m7c.X(mi6Var, j6c.t6, f6cVar);
        m7c.G(mi6Var, j6c.F6, f6cVar);
        mi6Var.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
        if (on6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(mi6Var, zdf.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
