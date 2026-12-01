package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class ayc extends View {
    public final hyc a;

    public ayc(hyc hycVar, Context context) {
        super(context);
        this.a = hycVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        hyc hycVar = this.a;
        if (hycVar.Z0 > 0.0f) {
            boolean z = hycVar.Y0;
            float f4 = hycVar.V0;
            if (z) {
                pow = nsb.B(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = hycVar.Y0;
            if (!z2 && pow < 1.0f) {
                f = hycVar.Z0 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            gyc gycVar = hycVar.T0;
            if (gycVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                hycVar.t(canvas2, gycVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            gyc gycVar2 = hycVar.U0;
            if (gycVar2 != null) {
                if (hycVar.Y0) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                hycVar.t(canvas2, gycVar2, f2, f5, false);
            }
        }
    }
}
