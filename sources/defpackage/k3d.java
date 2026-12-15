package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class k3d extends View {
    public final r3d a;

    public k3d(r3d r3dVar, Context context) {
        super(context);
        this.a = r3dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        r3d r3dVar = this.a;
        if (r3dVar.Z0 > 0.0f) {
            boolean z = r3dVar.Y0;
            float f4 = r3dVar.V0;
            if (z) {
                pow = n4c.z(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = r3dVar.Y0;
            if (!z2 && pow < 1.0f) {
                f = r3dVar.Z0 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            q3d q3dVar = r3dVar.T0;
            if (q3dVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                r3dVar.t(canvas2, q3dVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            q3d q3dVar2 = r3dVar.U0;
            if (q3dVar2 != null) {
                if (r3dVar.Y0) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                r3dVar.t(canvas2, q3dVar2, f2, f5, false);
            }
        }
    }
}
