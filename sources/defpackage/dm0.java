package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
public final class dm0 extends u1e {
    public final Paint a = new Paint(1);
    public final Paint b;
    public final hm0 c;

    public dm0(hm0 hm0Var) {
        this.c = hm0Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(0);
    }

    @Override
    public final void b(Canvas canvas, f35 f35Var) {
        boolean z;
        hm0 hm0Var = this.c;
        gm0 gm0Var = hm0Var.S;
        int i = hm0Var.c;
        if (i != 0) {
            int p1 = lvb.p1(i / 255.0f, hm0Var.y);
            if (Color.alpha(hm0Var.x) > 0 && i == 255) {
                float f = hm0Var.X;
                if (f > 0.0f) {
                    float f2 = hm0Var.V;
                    float f3 = hm0Var.W;
                    int p12 = lvb.p1(f, hm0Var.x);
                    Paint paint = this.b;
                    paint.setShadowLayer(f2, 0.0f, f3, p12);
                    gm0Var.d(canvas, paint, hm0Var.U);
                }
            }
            Rect rect = gm0Var.m;
            float f4 = rect.left;
            float f5 = hm0Var.d;
            float f6 = f4 + f5;
            float f7 = rect.top;
            float f8 = hm0Var.e;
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
            canvas.clipPath(gm0Var.k);
            canvas.translate(rect.left, rect.top);
            canvas.translate(-f6, -f9);
            f35Var.e(f6, f9, f11, f13, canvas);
            canvas.restore();
            if (Color.alpha(p1) > 0) {
                Paint paint2 = this.a;
                paint2.setColor(p1);
                gm0Var.c(canvas, paint2);
            }
            if (z2) {
                canvas.restore();
            }
        }
    }
}
