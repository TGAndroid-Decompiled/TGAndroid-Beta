package defpackage;

import android.content.Context;
public final class rib extends oh5 {
    public final in r;

    public rib(Context context, trb trbVar) {
        super(context, trbVar);
        int i;
        in inVar = new in(context, true, true, true);
        this.r = inVar;
        inVar.b(0.45f, 240L, v43.h);
        if (xd6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        inVar.setGravity(i);
        inVar.setTextSize(hl.M(15.0f));
        inVar.setTypeface(hl.o());
        vsb.U(inVar, xrb.L6, trbVar);
        addView(inVar, rwe.d(-2, 24.0f, (xd6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        vsb.h(xrb.h5, trbVar, this);
    }
}
