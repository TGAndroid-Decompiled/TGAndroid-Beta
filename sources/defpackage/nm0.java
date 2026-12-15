package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
public final class nm0 extends r4e {
    public final Paint a = new Paint(1);
    public final Paint b;
    public final rm0 c;

    public nm0(rm0 rm0Var) {
        this.c = rm0Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(0);
    }

    @Override
    public final void b(Canvas canvas, g55 g55Var) {
        boolean z;
        rm0 rm0Var = this.c;
        qm0 qm0Var = rm0Var.T;
        int i = rm0Var.c;
        if (i != 0) {
            int p1 = gyb.p1(i / 255.0f, rm0Var.y);
            if (Color.alpha(rm0Var.x) > 0 && i == 255) {
                float f = rm0Var.Z;
                if (f > 0.0f) {
                    float f2 = rm0Var.W;
                    float f3 = rm0Var.X;
                    float f4 = rm0Var.Y;
                    int p12 = gyb.p1(f, rm0Var.x);
                    Paint paint = this.b;
                    paint.setShadowLayer(f2, f3, f4, p12);
                    qm0Var.d(canvas, paint, rm0Var.V);
                }
            }
            Rect rect = qm0Var.m;
            float f5 = rect.left;
            float f6 = rm0Var.d;
            float f7 = f5 + f6;
            float f8 = rect.top;
            float f9 = rm0Var.e;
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
            canvas.clipPath(qm0Var.k);
            canvas.translate(rect.left, rect.top);
            canvas.translate(-f7, -f10);
            g55Var.J(f7, f10, f12, f14, canvas);
            canvas.restore();
            if (Color.alpha(p1) > 0) {
                Paint paint2 = this.a;
                paint2.setColor(p1);
                qm0Var.c(canvas, paint2);
            }
            if (z2) {
                canvas.restore();
            }
        }
    }
}
