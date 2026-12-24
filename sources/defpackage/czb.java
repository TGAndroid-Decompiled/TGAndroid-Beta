package defpackage;

import android.content.Context;
public final class czb extends xr5 {
    public final kp r;

    public czb(Context context, h8c h8cVar) {
        super(context, h8cVar);
        int i;
        kp kpVar = new kp(context, true, true, true);
        this.r = kpVar;
        kpVar.b(0.45f, 240L, m93.h);
        if (xo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        kpVar.setGravity(i);
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setTypeface(cn.o());
        n9c.U(kpVar, l8c.F6, h8cVar);
        addView(kpVar, mgf.d(-2, 24.0f, (xo6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        n9c.h(l8c.b5, h8cVar, this);
    }
}
