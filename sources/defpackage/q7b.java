package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class q7b extends af0 {
    public final stb H;
    public final s7b I;

    public q7b(s7b s7bVar, Context context, stb stbVar) {
        super(context);
        this.I = s7bVar;
        this.H = stbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        s7b s7bVar = this.I;
        kcb kcbVar = s7bVar.r;
        m7b m7bVar = s7bVar.w;
        if (m7bVar != null && (m7bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = ol.M(1.0f);
            kcbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            kcbVar.a = false;
            kcbVar.b = false;
            kcbVar.v = true;
            kcbVar.o = false;
            kcbVar.z = 1;
            kcbVar.J = this.H;
            ncb.h(0L, canvas, this.a, kcbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
