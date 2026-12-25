package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
public final class hf9 {
    public final vp2 a;
    public boolean b;
    public gf9 c;
    public final io d;
    public final io e;
    public final io f;
    public final io[] g;
    public final io[] h;
    public final Paint i;
    private final Path j;

    public hf9(vp2 vp2Var) {
        Paint paint = new Paint(1);
        this.i = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-8697);
        paint.setStrokeWidth(cn.M(6.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setShadowLayer(1.0804527E9f, 0.0f, cn.M(3.0f), cn.M(6.0f));
        this.j = new Path();
        this.a = vp2Var;
        k93 k93Var = k93.g;
        this.d = new io(0.0f, vp2Var, 0L, 320L, k93Var);
        this.e = new io(0.0f, vp2Var, 0L, 160L, k93Var);
        this.f = new io(0.0f, vp2Var, 0L, 160L, k93Var);
        this.g = new io[]{new io(0.0f, vp2Var, 0L, 160L, k93Var), new io(0.0f, vp2Var, 0L, 160L, k93Var), new io(0.0f, vp2Var, 0L, 160L, k93Var), new io(0.0f, vp2Var, 0L, 160L, k93Var)};
        this.h = new io[]{new io(0.0f, vp2Var, 0L, 160L, k93Var), new io(0.0f, vp2Var, 0L, 160L, k93Var), new io(0.0f, vp2Var, 0L, 160L, k93Var), new io(0.0f, vp2Var, 0L, 160L, k93Var)};
    }

    public final void a(Canvas canvas, RectF rectF) {
        int i;
        gf9 gf9Var = this.c;
        if (gf9Var != null && gf9Var.b.length > 0) {
            float e = this.d.e(this.b);
            int i2 = 0;
            float f = this.e.f(false, this.c.c);
            float width = (rectF.width() * f) + rectF.left;
            float f2 = this.f.f(false, this.c.d);
            float height = (rectF.height() * f2) + rectF.top;
            float V1 = cn.V1(0.5f, 1.1f, e);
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
                    gf9 gf9Var2 = this.c;
                    PointF[] pointFArr = gf9Var2.b;
                    PointF pointF = pointFArr[i4];
                    PointF pointF2 = pointFArr[i3];
                    PointF pointF3 = pointFArr[i];
                    float f3 = rectF.left;
                    float f4 = e;
                    io[] ioVarArr = this.g;
                    float f5 = f;
                    float width2 = (rectF.width() * (ioVarArr[i4].f(false, pointF.x - gf9Var2.c) + f5)) + f3;
                    float f6 = rectF.top;
                    io[] ioVarArr2 = this.h;
                    float height2 = (rectF.height() * (ioVarArr2[i4].f(false, pointF.y - this.c.d) + f2)) + f6;
                    float width3 = (rectF.width() * (ioVarArr[i3].f(false, pointF2.x - this.c.c) + f5)) + rectF.left;
                    float height3 = (rectF.height() * (ioVarArr2[i3].f(false, pointF2.y - this.c.d) + f2)) + rectF.top;
                    float width4 = (rectF.width() * (ioVarArr[i].f(false, pointF3.x - this.c.c) + f5)) + rectF.left;
                    float height4 = (rectF.height() * (ioVarArr2[i].f(false, pointF3.y - this.c.d) + f2)) + rectF.top;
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

    public final void b(gf9 gf9Var) {
        boolean z = false;
        if (gf9Var != null) {
            this.c = gf9Var;
            float f = gf9Var.d;
            float f2 = gf9Var.c;
            PointF[] pointFArr = gf9Var.b;
            if (!this.b) {
                this.e.f(true, f2);
                this.f.f(true, f);
                for (int i = 0; i < Math.min(4, pointFArr.length); i++) {
                    this.g[i].f(true, pointFArr[i].x - f2);
                    this.h[i].f(true, pointFArr[i].y - f);
                }
            }
        }
        if (gf9Var != null) {
            z = true;
        }
        this.b = z;
        this.a.run();
    }
}
