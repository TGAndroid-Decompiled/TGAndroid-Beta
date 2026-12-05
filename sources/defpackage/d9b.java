package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class d9b extends bf0 {
    public final hvb H;
    public final f9b I;

    public d9b(f9b f9bVar, Context context, hvb hvbVar) {
        super(context);
        this.I = f9bVar;
        this.H = hvbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        f9b f9bVar = this.I;
        aeb aebVar = f9bVar.r;
        z8b z8bVar = f9bVar.w;
        if (z8bVar != null && (z8bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = pl.M(1.0f);
            aebVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            aebVar.a = false;
            aebVar.b = false;
            aebVar.v = true;
            aebVar.o = false;
            aebVar.z = 1;
            aebVar.J = this.H;
            deb.h(0L, canvas, this.a, aebVar);
            return;
        }
        super.onDraw(canvas);
    }
}
