package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class nkb extends yg0 {
    public final z6c K;
    public final pkb L;

    public nkb(pkb pkbVar, Context context, z6c z6cVar) {
        super(context);
        this.L = pkbVar;
        this.K = z6cVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        pkb pkbVar = this.L;
        ipb ipbVar = pkbVar.r;
        kkb kkbVar = pkbVar.w;
        if (kkbVar != null && (kkbVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = cn.M(1.0f);
            ipbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            ipbVar.a = false;
            ipbVar.b = false;
            ipbVar.v = true;
            ipbVar.o = false;
            ipbVar.z = 1;
            ipbVar.J = this.K;
            lpb.h(0L, canvas, this.a, ipbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
