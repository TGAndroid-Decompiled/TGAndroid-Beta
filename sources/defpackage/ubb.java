package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class ubb extends mf0 {
    public final ayb H;
    public final wbb I;

    public ubb(wbb wbbVar, Context context, ayb aybVar) {
        super(context);
        this.I = wbbVar;
        this.H = aybVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        wbb wbbVar = this.I;
        pgb pgbVar = wbbVar.r;
        qbb qbbVar = wbbVar.w;
        if (qbbVar != null && (qbbVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = bm.M(1.0f);
            pgbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            pgbVar.a = false;
            pgbVar.b = false;
            pgbVar.v = true;
            pgbVar.o = false;
            pgbVar.z = 1;
            pgbVar.J = this.H;
            sgb.h(0L, canvas, this.a, pgbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
