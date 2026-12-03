package defpackage;

import android.content.Context;
public final class qkb extends hj5 {
    public final vn r;

    public qkb(Context context, stb stbVar) {
        super(context, stbVar);
        int i;
        vn vnVar = new vn(context, true, true, true);
        this.r = vnVar;
        vnVar.b(0.45f, 240L, k63.h);
        if (qf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        vnVar.setGravity(i);
        vnVar.setTextSize(pl.M(15.0f));
        vnVar.setTypeface(pl.o());
        uub.U(vnVar, wtb.L6, stbVar);
        addView(vnVar, sye.d(-2, 24.0f, (qf6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        uub.h(wtb.h5, stbVar, this);
    }
}
