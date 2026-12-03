package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
public final class cm0 extends e0e {
    public final Paint a = new Paint(1);
    public final Paint b;
    public final gm0 c;

    public cm0(gm0 gm0Var) {
        this.c = gm0Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(0);
    }

    @Override
    public final void b(Canvas canvas, v25 v25Var) {
        boolean z;
        gm0 gm0Var = this.c;
        fm0 fm0Var = gm0Var.S;
        int i = gm0Var.c;
        if (i != 0) {
            int p1 = wtb.p1(i / 255.0f, gm0Var.y);
            if (Color.alpha(gm0Var.x) > 0 && i == 255) {
                float f = gm0Var.X;
                if (f > 0.0f) {
                    float f2 = gm0Var.V;
                    float f3 = gm0Var.W;
                    int p12 = wtb.p1(f, gm0Var.x);
                    Paint paint = this.b;
                    paint.setShadowLayer(f2, 0.0f, f3, p12);
                    fm0Var.d(canvas, paint, gm0Var.U);
                }
            }
            Rect rect = fm0Var.m;
            float f4 = rect.left;
            float f5 = gm0Var.d;
            float f6 = f4 + f5;
            float f7 = rect.top;
            float f8 = gm0Var.e;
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
            canvas.clipPath(fm0Var.k);
            canvas.translate(rect.left, rect.top);
            canvas.translate(-f6, -f9);
            v25Var.e(f6, f9, f11, f13, canvas);
            canvas.restore();
            if (Color.alpha(p1) > 0) {
                Paint paint2 = this.a;
                paint2.setColor(p1);
                fm0Var.c(canvas, paint2);
            }
            if (z2) {
                canvas.restore();
            }
        }
    }
}
