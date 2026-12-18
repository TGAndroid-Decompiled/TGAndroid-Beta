package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class ojb extends xf0 {
    public final f6c K;
    public final qjb L;

    public ojb(qjb qjbVar, Context context, f6c f6cVar) {
        super(context);
        this.L = qjbVar;
        this.K = f6cVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        qjb qjbVar = this.L;
        job jobVar = qjbVar.r;
        ljb ljbVar = qjbVar.w;
        if (ljbVar != null && (ljbVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = cm.M(1.0f);
            jobVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            jobVar.a = false;
            jobVar.b = false;
            jobVar.v = true;
            jobVar.o = false;
            jobVar.z = 1;
            jobVar.J = this.K;
            mob.h(0L, canvas, this.a, jobVar);
            return;
        }
        super.onDraw(canvas);
    }
}
