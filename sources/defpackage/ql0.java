package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
public final class ql0 extends ezd {
    public final Paint a = new Paint(1);
    public final Paint b;
    public final ul0 c;

    public ql0(ul0 ul0Var) {
        this.c = ul0Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(0);
    }

    @Override
    public final void b(Canvas canvas, c25 c25Var) {
        boolean z;
        ul0 ul0Var = this.c;
        tl0 tl0Var = ul0Var.S;
        int i = ul0Var.c;
        if (i != 0) {
            int p1 = ctb.p1(i / 255.0f, ul0Var.y);
            if (Color.alpha(ul0Var.x) > 0 && i == 255) {
                float f = ul0Var.X;
                if (f > 0.0f) {
                    float f2 = ul0Var.V;
                    float f3 = ul0Var.W;
                    int p12 = ctb.p1(f, ul0Var.x);
                    Paint paint = this.b;
                    paint.setShadowLayer(f2, 0.0f, f3, p12);
                    tl0Var.d(canvas, paint, ul0Var.U);
                }
            }
            Rect rect = tl0Var.m;
            float f4 = rect.left;
            float f5 = ul0Var.d;
            float f6 = f4 + f5;
            float f7 = rect.top;
            float f8 = ul0Var.e;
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
            canvas.clipPath(tl0Var.k);
            canvas.translate(rect.left, rect.top);
            canvas.translate(-f6, -f9);
            c25Var.e(f6, f9, f11, f13, canvas);
            canvas.restore();
            if (Color.alpha(p1) > 0) {
                Paint paint2 = this.a;
                paint2.setColor(p1);
                tl0Var.c(canvas, paint2);
            }
            if (z2) {
                canvas.restore();
            }
        }
    }
}
