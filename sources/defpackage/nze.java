package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class nze extends View {
    public final uze a;

    public nze(uze uzeVar, Context context) {
        super(context);
        this.a = uzeVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        uze uzeVar = this.a;
        if (uzeVar.c1 > 0.0f) {
            boolean z = uzeVar.b1;
            float f4 = uzeVar.Y0;
            if (z) {
                pow = ayb.B(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = uzeVar.b1;
            if (!z2 && pow < 1.0f) {
                f = uzeVar.c1 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            tze tzeVar = uzeVar.W0;
            if (tzeVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                uzeVar.t(canvas2, tzeVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            tze tzeVar2 = uzeVar.X0;
            if (tzeVar2 != null) {
                if (uzeVar.b1) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                uzeVar.t(canvas2, tzeVar2, f2, f5, false);
            }
        }
    }
}
