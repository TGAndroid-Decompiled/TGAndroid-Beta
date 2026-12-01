package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class t6b extends ne0 {
    public final vsb H;
    public final v6b I;

    public t6b(v6b v6bVar, Context context, vsb vsbVar) {
        super(context);
        this.I = v6bVar;
        this.H = vsbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        v6b v6bVar = this.I;
        obb obbVar = v6bVar.r;
        p6b p6bVar = v6bVar.w;
        if (p6bVar != null && (p6bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = gl.M(1.0f);
            obbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            obbVar.a = false;
            obbVar.b = false;
            obbVar.v = true;
            obbVar.o = false;
            obbVar.z = 1;
            obbVar.J = this.H;
            rbb.h(0L, canvas, this.a, obbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
