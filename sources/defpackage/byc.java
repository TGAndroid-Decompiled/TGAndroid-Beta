package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class byc extends View {
    public final iyc a;

    public byc(iyc iycVar, Context context) {
        super(context);
        this.a = iycVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        iyc iycVar = this.a;
        if (iycVar.Z0 > 0.0f) {
            boolean z = iycVar.Y0;
            float f4 = iycVar.V0;
            if (z) {
                pow = psb.B(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = iycVar.Y0;
            if (!z2 && pow < 1.0f) {
                f = iycVar.Z0 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            hyc hycVar = iycVar.T0;
            if (hycVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                iycVar.t(canvas2, hycVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            hyc hycVar2 = iycVar.U0;
            if (hycVar2 != null) {
                if (iycVar.Y0) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                iycVar.t(canvas2, hycVar2, f2, f5, false);
            }
        }
    }
}
