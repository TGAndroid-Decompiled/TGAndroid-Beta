package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
public final class en0 extends fsg {
    public final Paint a = new Paint(1);
    public final Paint b;
    public final in0 c;

    public en0(in0 in0Var) {
        this.c = in0Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(0);
    }

    @Override
    public final void b(Canvas canvas, u65 u65Var) {
        boolean z;
        in0 in0Var = this.c;
        hn0 hn0Var = in0Var.V;
        int i = in0Var.c;
        if (i != 0) {
            int q1 = aje.q1(i / 255.0f, in0Var.y);
            if (Color.alpha(in0Var.x) > 0 && i == 255) {
                float f = in0Var.a0;
                if (f > 0.0f) {
                    float f2 = in0Var.Y;
                    float f3 = in0Var.Z;
                    int q12 = aje.q1(f, in0Var.x);
                    Paint paint = this.b;
                    paint.setShadowLayer(f2, 0.0f, f3, q12);
                    hn0Var.d(canvas, paint, in0Var.X);
                }
            }
            Rect rect = hn0Var.m;
            float f4 = rect.left;
            float f5 = in0Var.d;
            float f6 = f4 + f5;
            float f7 = rect.top;
            float f8 = in0Var.e;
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
            canvas.clipPath(hn0Var.k);
            canvas.translate(rect.left, rect.top);
            canvas.translate(-f6, -f9);
            u65Var.n(f6, f9, f11, f13, canvas);
            canvas.restore();
            if (Color.alpha(q1) > 0) {
                Paint paint2 = this.a;
                paint2.setColor(q1);
                hn0Var.c(canvas, paint2);
            }
            if (z2) {
                canvas.restore();
            }
        }
    }
}
