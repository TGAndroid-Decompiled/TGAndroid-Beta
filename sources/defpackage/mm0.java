package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
public final class mm0 extends s2e {
    public final Paint a = new Paint(1);
    public final Paint b;
    public final qm0 c;

    public mm0(qm0 qm0Var) {
        this.c = qm0Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(0);
    }

    @Override
    public final void b(Canvas canvas, q45 q45Var) {
        boolean z;
        qm0 qm0Var = this.c;
        pm0 pm0Var = qm0Var.T;
        int i = qm0Var.c;
        if (i != 0) {
            int r1 = nwb.r1(i / 255.0f, qm0Var.y);
            if (Color.alpha(qm0Var.x) > 0 && i == 255) {
                float f = qm0Var.Z;
                if (f > 0.0f) {
                    float f2 = qm0Var.W;
                    float f3 = qm0Var.X;
                    float f4 = qm0Var.Y;
                    int r12 = nwb.r1(f, qm0Var.x);
                    Paint paint = this.b;
                    paint.setShadowLayer(f2, f3, f4, r12);
                    pm0Var.d(canvas, paint, qm0Var.V);
                }
            }
            Rect rect = pm0Var.m;
            float f5 = rect.left;
            float f6 = qm0Var.d;
            float f7 = f5 + f6;
            float f8 = rect.top;
            float f9 = qm0Var.e;
            float f10 = f8 + f9;
            float f11 = rect.right;
            float f12 = f11 + f6;
            float f13 = rect.bottom;
            float f14 = f13 + f9;
            if (i != 255) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            if (z2) {
                canvas.saveLayerAlpha(f5, f8, f11, f13, i);
            }
            canvas.save();
            canvas.clipPath(pm0Var.k);
            canvas.translate(rect.left, rect.top);
            canvas.translate(-f7, -f10);
            q45Var.J(f7, f10, f12, f14, canvas);
            canvas.restore();
            if (Color.alpha(r1) > 0) {
                Paint paint2 = this.a;
                paint2.setColor(r1);
                pm0Var.c(canvas, paint2);
            }
            if (z2) {
                canvas.restore();
            }
        }
    }
}
