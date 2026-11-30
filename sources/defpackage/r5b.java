package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class r5b extends de0 {
    public final trb H;
    public final t5b I;

    public r5b(t5b t5bVar, Context context, trb trbVar) {
        super(context);
        this.I = t5bVar;
        this.H = trbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        t5b t5bVar = this.I;
        mab mabVar = t5bVar.r;
        n5b n5bVar = t5bVar.w;
        if (n5bVar != null && (n5bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = hl.M(1.0f);
            mabVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            mabVar.a = false;
            mabVar.b = false;
            mabVar.v = true;
            mabVar.o = false;
            mabVar.z = 1;
            mabVar.J = this.H;
            pab.h(0L, canvas, this.a, mabVar);
            return;
        }
        super.onDraw(canvas);
    }
}
