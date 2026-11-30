package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class l4b extends de0 {
    public final kqb H;
    public final n4b I;

    public l4b(n4b n4bVar, Context context, kqb kqbVar) {
        super(context);
        this.I = n4bVar;
        this.H = kqbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        n4b n4bVar = this.I;
        f9b f9bVar = n4bVar.r;
        h4b h4bVar = n4bVar.w;
        if (h4bVar != null && (h4bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = gl.M(1.0f);
            f9bVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            f9bVar.a = false;
            f9bVar.b = false;
            f9bVar.v = true;
            f9bVar.o = false;
            f9bVar.z = 1;
            f9bVar.J = this.H;
            i9b.h(0L, canvas, this.a, f9bVar);
            return;
        }
        super.onDraw(canvas);
    }
}
