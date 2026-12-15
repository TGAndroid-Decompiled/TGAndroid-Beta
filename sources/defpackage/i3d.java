package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class i3d extends View {
    public final p3d a;

    public i3d(p3d p3dVar, Context context) {
        super(context);
        this.a = p3dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float pow;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        p3d p3dVar = this.a;
        if (p3dVar.Z0 > 0.0f) {
            boolean z = p3dVar.Y0;
            float f4 = p3dVar.V0;
            if (z) {
                pow = l4c.z(f4, 2.0f, 3.0f, f4 * f4);
            } else {
                pow = 1.0f - ((float) Math.pow(1.0f - f4, 4.0d));
            }
            boolean z2 = p3dVar.Y0;
            if (!z2 && pow < 1.0f) {
                f = p3dVar.Z0 * 1.2f * pow;
            } else {
                f = -1.0f;
            }
            float f5 = f;
            o3d o3dVar = p3dVar.T0;
            if (o3dVar != null && pow < 1.0f) {
                if (z2) {
                    f3 = 1.0f - pow;
                } else {
                    f3 = 1.0f;
                }
                canvas2 = canvas;
                p3dVar.t(canvas2, o3dVar, f3, f5, true);
            } else {
                canvas2 = canvas;
            }
            o3d o3dVar2 = p3dVar.U0;
            if (o3dVar2 != null) {
                if (p3dVar.Y0) {
                    f2 = pow;
                } else {
                    f2 = 1.0f;
                }
                p3dVar.t(canvas2, o3dVar2, f2, f5, false);
            }
        }
    }
}
