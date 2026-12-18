package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class sdd extends View {
    public final zdd a;

    public sdd(zdd zddVar, Context context) {
        super(context);
        this.a = zddVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        zdd zddVar = this.a;
        if (zddVar.c1 > 0.0f) {
            boolean z = zddVar.b1;
            float f4 = zddVar.Y0;
            if (z) {
                pow = cyb.B(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = zddVar.b1;
            if (!z2 && pow < 1.0f) {
                f = zddVar.c1 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            ydd yddVar = zddVar.W0;
            if (yddVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                zddVar.t(canvas2, yddVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            ydd yddVar2 = zddVar.X0;
            if (yddVar2 != null) {
                if (zddVar.b1) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                zddVar.t(canvas2, yddVar2, f2, f5, false);
            }
        }
    }
}
