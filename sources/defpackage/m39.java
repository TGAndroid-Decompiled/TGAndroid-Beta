package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
public final class m39 {
    public final ol2 a;
    public boolean b;
    public l39 c;
    public final un d;
    public final un e;
    public final un f;
    public final un[] g;
    public final un[] h;
    public final Paint i;
    private final Path j;

    public m39(ol2 ol2Var) {
        Paint paint = new Paint(1);
        this.i = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-8697);
        paint.setStrokeWidth(pm.M(6.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setShadowLayer(1.0804527E9f, 0.0f, pm.M(3.0f), pm.M(6.0f));
        this.j = new Path();
        this.a = ol2Var;
        t43 t43Var = t43.g;
        this.d = new un(0.0f, ol2Var, 0L, 320L, t43Var);
        this.e = new un(0.0f, ol2Var, 0L, 160L, t43Var);
        this.f = new un(0.0f, ol2Var, 0L, 160L, t43Var);
        this.g = new un[]{new un(0.0f, ol2Var, 0L, 160L, t43Var), new un(0.0f, ol2Var, 0L, 160L, t43Var), new un(0.0f, ol2Var, 0L, 160L, t43Var), new un(0.0f, ol2Var, 0L, 160L, t43Var)};
        this.h = new un[]{new un(0.0f, ol2Var, 0L, 160L, t43Var), new un(0.0f, ol2Var, 0L, 160L, t43Var), new un(0.0f, ol2Var, 0L, 160L, t43Var), new un(0.0f, ol2Var, 0L, 160L, t43Var)};
    }

    public final void a(Canvas canvas, RectF rectF) {
        int i;
        l39 l39Var = this.c;
        if (l39Var != null && l39Var.b.length > 0) {
            float e = this.d.e(this.b);
            int i2 = 0;
            float f = this.e.f(false, this.c.c);
            float width = (rectF.width() * f) + rectF.left;
            float f2 = this.f.f(false, this.c.d);
            float height = (rectF.height() * f2) + rectF.top;
            float V1 = pm.V1(0.5f, 1.1f, e);
            canvas.save();
            canvas.scale(V1, V1, width, height);
            if (e > 0.0f) {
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
                    l39 l39Var2 = this.c;
                    PointF[] pointFArr = l39Var2.b;
                    PointF pointF = pointFArr[i4];
                    PointF pointF2 = pointFArr[i3];
                    PointF pointF3 = pointFArr[i];
                    float f3 = rectF.left;
                    float f4 = e;
                    un[] unVarArr = this.g;
                    float f5 = f;
                    float width2 = (rectF.width() * (unVarArr[i4].f(false, pointF.x - l39Var2.c) + f5)) + f3;
                    float f6 = rectF.top;
                    un[] unVarArr2 = this.h;
                    float height2 = (rectF.height() * (unVarArr2[i4].f(false, pointF.y - this.c.d) + f2)) + f6;
                    float width3 = (rectF.width() * (unVarArr[i3].f(false, pointF2.x - this.c.c) + f5)) + rectF.left;
                    float height3 = (rectF.height() * (unVarArr2[i3].f(false, pointF2.y - this.c.d) + f2)) + rectF.top;
                    float width4 = (rectF.width() * (unVarArr[i].f(false, pointF3.x - this.c.c) + f5)) + rectF.left;
                    float height4 = (rectF.height() * (unVarArr2[i].f(false, pointF3.y - this.c.d) + f2)) + rectF.top;
                    this.j.moveTo(((width2 - width3) * 0.18f) + width3, ((height2 - height3) * 0.18f) + height3);
                    this.j.lineTo(width3, height3);
                    this.j.lineTo(((width4 - width3) * 0.18f) + width3, ((height4 - height3) * 0.18f) + height3);
                    i2 = 0;
                    i3 = i5;
                    e = f4;
                    f = f5;
                }
                int i6 = (int) (e * 255.0f);
                Paint paint = this.i;
                paint.setAlpha(i6);
                canvas.drawPath(this.j, paint);
            }
            canvas.restore();
        }
    }

    public final void b(l39 l39Var) {
        boolean z = false;
        if (l39Var != null) {
            this.c = l39Var;
            float f = l39Var.d;
            float f2 = l39Var.c;
            PointF[] pointFArr = l39Var.b;
            if (!this.b) {
                this.e.f(true, f2);
                this.f.f(true, f);
                for (int i = 0; i < Math.min(4, pointFArr.length); i++) {
                    this.g[i].f(true, pointFArr[i].x - f2);
                    this.h[i].f(true, pointFArr[i].y - f);
                }
            }
        }
        if (l39Var != null) {
            z = true;
        }
        this.b = z;
        this.a.run();
    }
}
