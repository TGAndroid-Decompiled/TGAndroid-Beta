package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class ttf extends View {
    public final auf a;

    public ttf(auf aufVar, Context context) {
        super(context);
        this.a = aufVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        auf aufVar = this.a;
        if (aufVar.c1 > 0.0f) {
            boolean z = aufVar.b1;
            float f4 = aufVar.Y0;
            if (z) {
                pow = mob.B(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = aufVar.b1;
            if (!z2 && pow < 1.0f) {
                f = aufVar.c1 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            ztf ztfVar = aufVar.W0;
            if (ztfVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                aufVar.t(canvas2, ztfVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            ztf ztfVar2 = aufVar.X0;
            if (ztfVar2 != null) {
                if (aufVar.b1) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                aufVar.t(canvas2, ztfVar2, f2, f5, false);
            }
        }
    }
}
