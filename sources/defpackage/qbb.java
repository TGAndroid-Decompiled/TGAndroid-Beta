package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class qbb extends mf0 {
    public final rxb H;
    public final sbb I;

    public qbb(sbb sbbVar, Context context, rxb rxbVar) {
        super(context);
        this.I = sbbVar;
        this.H = rxbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        sbb sbbVar = this.I;
        lgb lgbVar = sbbVar.r;
        mbb mbbVar = sbbVar.w;
        if (mbbVar != null && (mbbVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = bm.M(1.0f);
            lgbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            lgbVar.a = false;
            lgbVar.b = false;
            lgbVar.v = true;
            lgbVar.o = false;
            lgbVar.z = 1;
            lgbVar.J = this.H;
            ogb.h(0L, canvas, this.a, lgbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
