package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class q7b extends bf0 {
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
        lcb lcbVar = s7bVar.r;
        m7b m7bVar = s7bVar.w;
        if (m7bVar != null && (m7bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = pl.M(1.0f);
            lcbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            lcbVar.a = false;
            lcbVar.b = false;
            lcbVar.v = true;
            lcbVar.o = false;
            lcbVar.z = 1;
            lcbVar.J = this.H;
            ocb.h(0L, canvas, this.a, lcbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
