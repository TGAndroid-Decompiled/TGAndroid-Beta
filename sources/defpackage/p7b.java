package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class p7b extends af0 {
    public final rtb H;
    public final r7b I;

    public p7b(r7b r7bVar, Context context, rtb rtbVar) {
        super(context);
        this.I = r7bVar;
        this.H = rtbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        r7b r7bVar = this.I;
        jcb jcbVar = r7bVar.r;
        l7b l7bVar = r7bVar.w;
        if (l7bVar != null && (l7bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = ol.M(1.0f);
            jcbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            jcbVar.a = false;
            jcbVar.b = false;
            jcbVar.v = true;
            jcbVar.o = false;
            jcbVar.z = 1;
            jcbVar.J = this.H;
            mcb.h(0L, canvas, this.a, jcbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
