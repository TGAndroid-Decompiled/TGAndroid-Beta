package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class mlb extends yg0 {
    public final h8c K;
    public final olb L;

    public mlb(olb olbVar, Context context, h8c h8cVar) {
        super(context);
        this.L = olbVar;
        this.K = h8cVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        olb olbVar = this.L;
        hqb hqbVar = olbVar.r;
        jlb jlbVar = olbVar.w;
        if (jlbVar != null && (jlbVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = cn.M(1.0f);
            hqbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            hqbVar.a = false;
            hqbVar.b = false;
            hqbVar.v = true;
            hqbVar.o = false;
            hqbVar.z = 1;
            hqbVar.J = this.K;
            kqb.h(0L, canvas, this.a, hqbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
