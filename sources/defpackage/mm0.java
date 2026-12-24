package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
public final class mm0 extends r7e {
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
    public final void b(Canvas canvas, p55 p55Var) {
        boolean z;
        qm0 qm0Var = this.c;
        pm0 pm0Var = qm0Var.S;
        int i = qm0Var.c;
        if (i != 0) {
            int p1 = p0c.p1(i / 255.0f, qm0Var.y);
            if (Color.alpha(qm0Var.x) > 0 && i == 255) {
                float f = qm0Var.X;
                if (f > 0.0f) {
                    float f2 = qm0Var.V;
                    float f3 = qm0Var.W;
                    int p12 = p0c.p1(f, qm0Var.x);
                    Paint paint = this.b;
                    paint.setShadowLayer(f2, 0.0f, f3, p12);
                    pm0Var.d(canvas, paint, qm0Var.U);
                }
            }
            Rect rect = pm0Var.m;
            float f4 = rect.left;
            float f5 = qm0Var.d;
            float f6 = f4 + f5;
            float f7 = rect.top;
            float f8 = qm0Var.e;
            float f9 = f7 + f8;
            float f10 = rect.right;
            float f11 = f10 + f5;
            float f12 = rect.bottom;
            float f13 = f12 + f8;
            if (i != 255) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            if (z2) {
                canvas.saveLayerAlpha(f4, f7, f10, f12, i);
            }
            canvas.save();
            canvas.clipPath(pm0Var.k);
            canvas.translate(rect.left, rect.top);
            canvas.translate(-f6, -f9);
            p55Var.f(f6, f9, f11, f13, canvas);
            canvas.restore();
            if (Color.alpha(p1) > 0) {
                Paint paint2 = this.a;
                paint2.setColor(p1);
                pm0Var.c(canvas, paint2);
            }
            if (z2) {
                canvas.restore();
            }
        }
    }
}
