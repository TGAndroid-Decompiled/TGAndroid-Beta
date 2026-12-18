package defpackage;

import android.content.Context;
public final class axb extends qq5 {
    public final ko r;

    public axb(Context context, f6c f6cVar) {
        super(context, f6cVar);
        int i;
        ko koVar = new ko(context, true, true, true);
        this.r = koVar;
        koVar.b(0.45f, 240L, i83.h);
        if (on6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        koVar.setGravity(i);
        koVar.setTextSize(cm.M(15.0f));
        koVar.setTypeface(cm.o());
        m7c.U(koVar, j6c.F6, f6cVar);
        addView(koVar, zdf.d(-2, 24.0f, (on6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        m7c.h(j6c.b5, f6cVar, this);
    }
}
