package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class g3d extends View {
    public final n3d a;

    public g3d(n3d n3dVar, Context context) {
        super(context);
        this.a = n3dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        n3d n3dVar = this.a;
        if (n3dVar.Z0 > 0.0f) {
            boolean z = n3dVar.Y0;
            float f4 = n3dVar.V0;
            if (z) {
                pow = j4c.z(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = n3dVar.Y0;
            if (!z2 && pow < 1.0f) {
                f = n3dVar.Z0 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            m3d m3dVar = n3dVar.T0;
            if (m3dVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                n3dVar.t(canvas2, m3dVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            m3d m3dVar2 = n3dVar.U0;
            if (m3dVar2 != null) {
                if (n3dVar.Y0) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                n3dVar.t(canvas2, m3dVar2, f2, f5, false);
            }
        }
    }
}
