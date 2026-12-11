package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class d1d extends View {
    public final k1d a;

    public d1d(k1d k1dVar, Context context) {
        super(context);
        this.a = k1dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        k1d k1dVar = this.a;
        if (k1dVar.Z0 > 0.0f) {
            boolean z = k1dVar.Y0;
            float f4 = k1dVar.V0;
            if (z) {
                pow = gwb.B(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = k1dVar.Y0;
            if (!z2 && pow < 1.0f) {
                f = k1dVar.Z0 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            j1d j1dVar = k1dVar.T0;
            if (j1dVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                k1dVar.t(canvas2, j1dVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            j1d j1dVar2 = k1dVar.U0;
            if (j1dVar2 != null) {
                if (k1dVar.Y0) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                k1dVar.t(canvas2, j1dVar2, f2, f5, false);
            }
        }
    }
}
