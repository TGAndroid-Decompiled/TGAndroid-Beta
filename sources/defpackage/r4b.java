package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class r4b extends df0 {
    public final wqb H;
    public final t4b I;

    public r4b(t4b t4bVar, Context context, wqb wqbVar) {
        super(context);
        this.I = t4bVar;
        this.H = wqbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int L;
        t4b t4bVar = this.I;
        n9b n9bVar = t4bVar.r;
        n4b n4bVar = t4bVar.w;
        if (n4bVar != null && (n4bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float L2 = hm.L(1.0f);
            n9bVar.F.set(L2, L2, getMeasuredWidth() - L, getMeasuredHeight() - L);
            n9bVar.a = false;
            n9bVar.b = false;
            n9bVar.v = true;
            n9bVar.o = false;
            n9bVar.z = 1;
            n9bVar.J = this.H;
            q9b.h(0L, canvas, this.a, n9bVar);
            return;
        }
        super.onDraw(canvas);
    }
}
