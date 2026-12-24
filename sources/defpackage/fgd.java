package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class fgd extends View {
    public final mgd a;

    public fgd(mgd mgdVar, Context context) {
        super(context);
        this.a = mgdVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        mgd mgdVar = this.a;
        if (mgdVar.c1 > 0.0f) {
            boolean z = mgdVar.b1;
            float f4 = mgdVar.Y0;
            if (z) {
                pow = xyb.B(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = mgdVar.b1;
            if (!z2 && pow < 1.0f) {
                f = mgdVar.c1 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            lgd lgdVar = mgdVar.W0;
            if (lgdVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                mgdVar.t(canvas2, lgdVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            lgd lgdVar2 = mgdVar.X0;
            if (lgdVar2 != null) {
                if (mgdVar.b1) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                mgdVar.t(canvas2, lgdVar2, f2, f5, false);
            }
        }
    }
}
