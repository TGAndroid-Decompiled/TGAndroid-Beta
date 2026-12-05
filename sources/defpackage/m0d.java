package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class m0d extends View {
    public final t0d a;

    public m0d(t0d t0dVar, Context context) {
        super(context);
        this.a = t0dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        t0d t0dVar = this.a;
        if (t0dVar.Z0 > 0.0f) {
            boolean z = t0dVar.Y0;
            float f4 = t0dVar.V0;
            if (z) {
                pow = wub.B(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = t0dVar.Y0;
            if (!z2 && pow < 1.0f) {
                f = t0dVar.Z0 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            s0d s0dVar = t0dVar.T0;
            if (s0dVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                t0dVar.t(canvas2, s0dVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            s0d s0dVar2 = t0dVar.U0;
            if (s0dVar2 != null) {
                if (t0dVar.Y0) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                t0dVar.t(canvas2, s0dVar2, f2, f5, false);
            }
        }
    }
}
