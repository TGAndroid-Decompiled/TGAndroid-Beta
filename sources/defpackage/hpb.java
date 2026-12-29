package defpackage;

import android.content.Context;
public final class hpb extends bm5 {
    public final vo r;

    public hpb(Context context, ule uleVar) {
        super(context, uleVar);
        int i;
        vo voVar = new vo(context, true, true, true);
        this.r = voVar;
        voVar.b(0.45f, 240L, i63.h);
        if (fj6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        voVar.setGravity(i);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTypeface(nm.o());
        ane.U(voVar, yle.F6, uleVar);
        addView(voVar, euh.d(-2, 24.0f, (fj6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        ane.h(yle.b5, uleVar, this);
    }
}
