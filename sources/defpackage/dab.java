package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class dab extends lf0 {
    public final ewb H;
    public final fab I;

    public dab(fab fabVar, Context context, ewb ewbVar) {
        super(context);
        this.I = fabVar;
        this.H = ewbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        fab fabVar = this.I;
        zeb zebVar = fabVar.r;
        z9b z9bVar = fabVar.w;
        if (z9bVar != null && (z9bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = am.M(1.0f);
            zebVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            zebVar.a = false;
            zebVar.b = false;
            zebVar.v = true;
            zebVar.o = false;
            zebVar.z = 1;
            zebVar.J = this.H;
            cfb.h(0L, canvas, this.a, zebVar);
            return;
        }
        super.onDraw(canvas);
    }
}
