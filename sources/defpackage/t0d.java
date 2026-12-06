package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class t0d extends View {
    public final a1d a;

    public t0d(a1d a1dVar, Context context) {
        super(context);
        this.a = a1dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        a1d a1dVar = this.a;
        if (a1dVar.Z0 > 0.0f) {
            boolean z = a1dVar.Y0;
            float f4 = a1dVar.V0;
            if (z) {
                pow = pvb.B(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = a1dVar.Y0;
            if (!z2 && pow < 1.0f) {
                f = a1dVar.Z0 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            z0d z0dVar = a1dVar.T0;
            if (z0dVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                a1dVar.t(canvas2, z0dVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            z0d z0dVar2 = a1dVar.U0;
            if (z0dVar2 != null) {
                if (a1dVar.Y0) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                a1dVar.t(canvas2, z0dVar2, f2, f5, false);
            }
        }
    }
}
