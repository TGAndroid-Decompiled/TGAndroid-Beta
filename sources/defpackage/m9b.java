package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class m9b extends gf0 {
    public final nvb H;
    public final o9b I;

    public m9b(o9b o9bVar, Context context, nvb nvbVar) {
        super(context);
        this.I = o9bVar;
        this.H = nvbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        o9b o9bVar = this.I;
        jeb jebVar = o9bVar.r;
        i9b i9bVar = o9bVar.w;
        if (i9bVar != null && (i9bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = ul.M(1.0f);
            jebVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            jebVar.a = false;
            jebVar.b = false;
            jebVar.v = true;
            jebVar.o = false;
            jebVar.z = 1;
            jebVar.J = this.H;
            meb.h(0L, canvas, this.a, jebVar);
            return;
        }
        super.onDraw(canvas);
    }
}
