package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class qdb extends mf0 {
    public final k0c H;
    public final sdb I;

    public qdb(sdb sdbVar, Context context, k0c k0cVar) {
        super(context);
        this.I = sdbVar;
        this.H = k0cVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        sdb sdbVar = this.I;
        lib libVar = sdbVar.r;
        mdb mdbVar = sdbVar.w;
        if (mdbVar != null && (mdbVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = bm.M(1.0f);
            libVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            libVar.a = false;
            libVar.b = false;
            libVar.v = true;
            libVar.o = false;
            libVar.z = 1;
            libVar.J = this.H;
            oib.h(0L, canvas, this.a, libVar);
            return;
        }
        super.onDraw(canvas);
    }
}
