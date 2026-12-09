package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class iab extends lf0 {
    public final iwb H;
    public final kab I;

    public iab(kab kabVar, Context context, iwb iwbVar) {
        super(context);
        this.I = kabVar;
        this.H = iwbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        kab kabVar = this.I;
        efb efbVar = kabVar.r;
        eab eabVar = kabVar.w;
        if (eabVar != null && (eabVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = bm.M(1.0f);
            efbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            efbVar.a = false;
            efbVar.b = false;
            efbVar.v = true;
            efbVar.o = false;
            efbVar.z = 1;
            efbVar.J = this.H;
            hfb.h(0L, canvas, this.a, efbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
