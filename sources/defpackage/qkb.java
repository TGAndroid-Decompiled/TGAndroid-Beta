package defpackage;

import android.content.Context;
public final class qkb extends gj5 {
    public final un r;

    public qkb(Context context, stb stbVar) {
        super(context, stbVar);
        int i;
        un unVar = new un(context, true, true, true);
        this.r = unVar;
        unVar.b(0.45f, 240L, j63.h);
        if (pf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        unVar.setGravity(i);
        unVar.setTextSize(ol.M(15.0f));
        unVar.setTypeface(ol.o());
        vub.U(unVar, xtb.L6, stbVar);
        addView(unVar, tye.d(-2, 24.0f, (pf6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        vub.h(xtb.h5, stbVar, this);
    }
}
