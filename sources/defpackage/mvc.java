package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class mvc extends View {
    public final tvc a;

    public mvc(tvc tvcVar, Context context) {
        super(context);
        this.a = tvcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        tvc tvcVar = this.a;
        if (tvcVar.Z0 > 0.0f) {
            boolean z = tvcVar.Y0;
            float f4 = tvcVar.V0;
            if (z) {
                pow = mqb.B(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = tvcVar.Y0;
            if (!z2 && pow < 1.0f) {
                f = tvcVar.Z0 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            svc svcVar = tvcVar.T0;
            if (svcVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                tvcVar.t(canvas2, svcVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            svc svcVar2 = tvcVar.U0;
            if (svcVar2 != null) {
                if (tvcVar.Y0) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                tvcVar.t(canvas2, svcVar2, f2, f5, false);
            }
        }
    }
}
