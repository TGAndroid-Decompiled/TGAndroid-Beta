package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class ved extends View {
    public final dfd a;

    public ved(dfd dfdVar, Context context) {
        super(context);
        this.a = dfdVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        dfd dfdVar = this.a;
        if (dfdVar.c1 > 0.0f) {
            boolean z = dfdVar.b1;
            float f4 = dfdVar.Y0;
            if (z) {
                pow = bxb.B(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = dfdVar.b1;
            if (!z2 && pow < 1.0f) {
                f = dfdVar.c1 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            cfd cfdVar = dfdVar.W0;
            if (cfdVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                dfdVar.t(canvas2, cfdVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            cfd cfdVar2 = dfdVar.X0;
            if (cfdVar2 != null) {
                if (dfdVar.b1) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                dfdVar.t(canvas2, cfdVar2, f2, f5, false);
            }
        }
    }
}
