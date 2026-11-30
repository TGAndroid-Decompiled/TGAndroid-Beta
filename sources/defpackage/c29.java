package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
public final class c29 {
    public final ql2 a;
    public boolean b;
    public b29 c;
    public final mm d;
    public final mm e;
    public final mm f;
    public final mm[] g;
    public final mm[] h;
    public final Paint i;
    private final Path j;

    public c29(ql2 ql2Var) {
        Paint paint = new Paint(1);
        this.i = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-8697);
        paint.setStrokeWidth(hl.M(6.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setShadowLayer(1.0804527E9f, 0.0f, hl.M(3.0f), hl.M(6.0f));
        this.j = new Path();
        this.a = ql2Var;
        v43 v43Var = v43.g;
        this.d = new mm(0.0f, ql2Var, 0L, 320L, v43Var);
        this.e = new mm(0.0f, ql2Var, 0L, 160L, v43Var);
        this.f = new mm(0.0f, ql2Var, 0L, 160L, v43Var);
        this.g = new mm[]{new mm(0.0f, ql2Var, 0L, 160L, v43Var), new mm(0.0f, ql2Var, 0L, 160L, v43Var), new mm(0.0f, ql2Var, 0L, 160L, v43Var), new mm(0.0f, ql2Var, 0L, 160L, v43Var)};
        this.h = new mm[]{new mm(0.0f, ql2Var, 0L, 160L, v43Var), new mm(0.0f, ql2Var, 0L, 160L, v43Var), new mm(0.0f, ql2Var, 0L, 160L, v43Var), new mm(0.0f, ql2Var, 0L, 160L, v43Var)};
    }

    public final void a(Canvas canvas, RectF rectF) {
        int i;
        b29 b29Var = this.c;
        if (b29Var != null && b29Var.b.length > 0) {
            float d = this.d.d(this.b);
            int i2 = 0;
            float e = this.e.e(false, this.c.c);
            float width = (rectF.width() * e) + rectF.left;
            float e2 = this.f.e(false, this.c.d);
            float height = (rectF.height() * e2) + rectF.top;
            float S1 = hl.S1(0.5f, 1.1f, d);
            canvas.save();
            canvas.scale(S1, S1, width, height);
            if (d > 0.0f) {
                this.j.rewind();
                int min = Math.min(4, this.c.b.length);
                int i3 = 0;
                while (i3 < min) {
                    int i4 = i3 - 1;
                    if (i4 < 0) {
                        i4 = min - 1;
                    }
                    int i5 = i3 + 1;
                    if (i5 >= min) {
                        i = i2;
                    } else {
                        i = i5;
                    }
                    b29 b29Var2 = this.c;
                    PointF[] pointFArr = b29Var2.b;
                    PointF pointF = pointFArr[i4];
                    PointF pointF2 = pointFArr[i3];
                    PointF pointF3 = pointFArr[i];
                    float f = rectF.left;
                    float f2 = d;
                    mm[] mmVarArr = this.g;
                    float f3 = e;
                    float width2 = (rectF.width() * (mmVarArr[i4].e(false, pointF.x - b29Var2.c) + f3)) + f;
                    float f4 = rectF.top;
                    mm[] mmVarArr2 = this.h;
                    float height2 = (rectF.height() * (mmVarArr2[i4].e(false, pointF.y - this.c.d) + e2)) + f4;
                    float width3 = (rectF.width() * (mmVarArr[i3].e(false, pointF2.x - this.c.c) + f3)) + rectF.left;
                    float height3 = (rectF.height() * (mmVarArr2[i3].e(false, pointF2.y - this.c.d) + e2)) + rectF.top;
                    float width4 = (rectF.width() * (mmVarArr[i].e(false, pointF3.x - this.c.c) + f3)) + rectF.left;
                    float height4 = (rectF.height() * (mmVarArr2[i].e(false, pointF3.y - this.c.d) + e2)) + rectF.top;
                    this.j.moveTo(((width2 - width3) * 0.18f) + width3, ((height2 - height3) * 0.18f) + height3);
                    this.j.lineTo(width3, height3);
                    this.j.lineTo(((width4 - width3) * 0.18f) + width3, ((height4 - height3) * 0.18f) + height3);
                    i2 = 0;
                    i3 = i5;
                    d = f2;
                    e = f3;
                }
                int i6 = (int) (d * 255.0f);
                Paint paint = this.i;
                paint.setAlpha(i6);
                canvas.drawPath(this.j, paint);
            }
            canvas.restore();
        }
    }

    public final void b(b29 b29Var) {
        boolean z = false;
        if (b29Var != null) {
            this.c = b29Var;
            float f = b29Var.d;
            float f2 = b29Var.c;
            PointF[] pointFArr = b29Var.b;
            if (!this.b) {
                this.e.e(true, f2);
                this.f.e(true, f);
                for (int i = 0; i < Math.min(4, pointFArr.length); i++) {
                    this.g[i].e(true, pointFArr[i].x - f2);
                    this.h[i].e(true, pointFArr[i].y - f);
                }
            }
        }
        if (b29Var != null) {
            z = true;
        }
        this.b = z;
        this.a.run();
    }
}
