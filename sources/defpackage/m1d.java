package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class m1d extends View {
    public final t1d a;

    public m1d(t1d t1dVar, Context context) {
        super(context);
        this.a = t1dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        t1d t1dVar = this.a;
        if (t1dVar.Z0 > 0.0f) {
            boolean z = t1dVar.Y0;
            float f4 = t1dVar.V0;
            if (z) {
                pow = kwb.B(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = t1dVar.Y0;
            if (!z2 && pow < 1.0f) {
                f = t1dVar.Z0 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            s1d s1dVar = t1dVar.T0;
            if (s1dVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                t1dVar.t(canvas2, s1dVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            s1d s1dVar2 = t1dVar.U0;
            if (s1dVar2 != null) {
                if (t1dVar.Y0) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                t1dVar.t(canvas2, s1dVar2, f2, f5, false);
            }
        }
    }
}
