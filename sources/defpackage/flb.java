package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class flb extends vg0 {
    public final krd K;
    public final hlb L;

    public flb(hlb hlbVar, Context context, krd krdVar) {
        super(context);
        this.L = hlbVar;
        this.K = krdVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        hlb hlbVar = this.L;
        aqb aqbVar = hlbVar.r;
        clb clbVar = hlbVar.w;
        if (clbVar != null && (clbVar.a instanceof c7c)) {
            float M2 = an.M(1.0f);
            aqbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            aqbVar.a = false;
            aqbVar.b = false;
            aqbVar.v = true;
            aqbVar.o = false;
            aqbVar.z = 1;
            aqbVar.J = this.K;
            dqb.h(0L, canvas, this.a, aqbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
