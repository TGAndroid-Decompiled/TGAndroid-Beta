package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
public final class dn0 extends ife {
    public final Paint a = new Paint(1);
    public final Paint b;
    public final hn0 c;

    public dn0(hn0 hn0Var) {
        this.c = hn0Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(0);
    }

    @Override
    public final void b(Canvas canvas, t95 t95Var) {
        boolean z;
        hn0 hn0Var = this.c;
        gn0 gn0Var = hn0Var.W;
        int i = hn0Var.c;
        if (i != 0) {
            int p1 = j6c.p1(i / 255.0f, hn0Var.y);
            if (Color.alpha(hn0Var.x) > 0 && i == 255) {
                float f = hn0Var.c0;
                if (f > 0.0f) {
                    float f2 = hn0Var.Z;
                    float f3 = hn0Var.a0;
                    float f4 = hn0Var.b0;
                    int p12 = j6c.p1(f, hn0Var.x);
                    Paint paint = this.b;
                    paint.setShadowLayer(f2, f3, f4, p12);
                    gn0Var.d(canvas, paint, hn0Var.Y);
                }
            }
            Rect rect = gn0Var.m;
            float f5 = rect.left;
            float f6 = hn0Var.d;
            float f7 = f5 + f6;
            float f8 = rect.top;
            float f9 = hn0Var.e;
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
            canvas.clipPath(gn0Var.k);
            canvas.translate(rect.left, rect.top);
            canvas.translate(-f7, -f10);
            t95Var.t(f7, f10, f12, f14, canvas);
            canvas.restore();
            if (Color.alpha(p1) > 0) {
                Paint paint2 = this.a;
                paint2.setColor(p1);
                gn0Var.c(canvas, paint2);
            }
            if (z2) {
                canvas.restore();
            }
        }
    }
}
