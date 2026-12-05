package defpackage;

import android.content.Context;
public final class dmb extends pj5 {
    public final vn r;

    public dmb(Context context, hvb hvbVar) {
        super(context, hvbVar);
        int i;
        vn vnVar = new vn(context, true, true, true);
        this.r = vnVar;
        vnVar.b(0.45f, 240L, j63.h);
        if (ag6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        vnVar.setGravity(i);
        vnVar.setTextSize(pl.M(15.0f));
        vnVar.setTypeface(pl.o());
        jwb.U(vnVar, lvb.L6, hvbVar);
        addView(vnVar, j0f.d(-2, 24.0f, (ag6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        jwb.h(lvb.h5, hvbVar, this);
    }
}
