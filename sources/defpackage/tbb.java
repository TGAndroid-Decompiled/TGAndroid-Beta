package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class tbb extends mf0 {
    public final yxb H;
    public final vbb I;

    public tbb(vbb vbbVar, Context context, yxb yxbVar) {
        super(context);
        this.I = vbbVar;
        this.H = yxbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        vbb vbbVar = this.I;
        ogb ogbVar = vbbVar.r;
        pbb pbbVar = vbbVar.w;
        if (pbbVar != null && (pbbVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = bm.M(1.0f);
            ogbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            ogbVar.a = false;
            ogbVar.b = false;
            ogbVar.v = true;
            ogbVar.o = false;
            ogbVar.z = 1;
            ogbVar.J = this.H;
            rgb.h(0L, canvas, this.a, ogbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
