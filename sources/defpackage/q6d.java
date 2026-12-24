package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class q6d extends View {
    public final x6d a;

    public q6d(x6d x6dVar, Context context) {
        super(context);
        this.a = x6dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        x6d x6dVar = this.a;
        if (x6dVar.Z0 > 0.0f) {
            boolean z = x6dVar.Y0;
            float f4 = x6dVar.V0;
            if (z) {
                pow = m0c.B(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = x6dVar.Y0;
            if (!z2 && pow < 1.0f) {
                f = x6dVar.Z0 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            w6d w6dVar = x6dVar.T0;
            if (w6dVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                x6dVar.t(canvas2, w6dVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            w6d w6dVar2 = x6dVar.U0;
            if (w6dVar2 != null) {
                if (x6dVar.Y0) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                x6dVar.t(canvas2, w6dVar2, f2, f5, false);
            }
        }
    }
}
