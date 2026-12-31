package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
public final class rwa extends Drawable {
    public final Paint a;
    public final LinearGradient[] b;
    public final Matrix c;
    public final un d;
    private final Path e;
    public final y2b f;
    public int g;
    public int h;

    public rwa() {
        Paint paint = new Paint(1);
        Paint paint2 = new Paint(1);
        this.a = new Paint(1);
        this.b = new LinearGradient[2];
        this.c = new Matrix();
        this.d = new un(1.0f, new jva(this, (byte) 3), 0L, 420L, t43.h);
        this.e = new Path();
        this.f = new y2b(1, 45);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(117440511);
        paint.setStrokeWidth(pm.O(1.0f));
        paint2.setStyle(style);
        paint2.setColor(301989887);
        paint2.setStrokeWidth(pm.O(0.6666667f));
    }

    public final void a(int i, int i2) {
        if (this.g == i && this.h == i2) {
            return;
        }
        LinearGradient[] linearGradientArr = this.b;
        linearGradientArr[0] = linearGradientArr[1];
        this.g = i;
        this.h = i2;
        linearGradientArr[1] = new LinearGradient(0.0f, 0.0f, 100.0f, 0.0f, new int[]{i, i2}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d.f(true, 0.0f);
        invalidateSelf();
    }

    @Override
    public final void draw(Canvas canvas) {
        pm.P.set(getBounds());
        float M = pm.M(24.0f);
        int i = 0;
        float f = this.d.f(false, 1.0f);
        while (true) {
            LinearGradient[] linearGradientArr = this.b;
            if (i < linearGradientArr.length) {
                if (linearGradientArr[i] != null) {
                    float pow = (float) Math.pow(1.0f - Math.abs(i - f), 0.5d);
                    if (pow > 0.0f) {
                        Matrix matrix = this.c;
                        matrix.reset();
                        RectF rectF = pm.P;
                        matrix.postScale(rectF.width() / 100.0f, 1.0f);
                        linearGradientArr[i].setLocalMatrix(matrix);
                        LinearGradient linearGradient = linearGradientArr[i];
                        Paint paint = this.a;
                        paint.setShader(linearGradient);
                        paint.setAlpha((int) (pow * 255.0f));
                        canvas.drawRoundRect(rectF, M, M, paint);
                    }
                }
                i++;
            } else {
                this.e.rewind();
                Path path = this.e;
                RectF rectF2 = pm.P;
                path.addRoundRect(rectF2, M, M, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.e);
                y2b y2bVar = this.f;
                y2bVar.g(rectF2);
                y2bVar.h = 30.0f;
                y2bVar.d();
                y2bVar.a(canvas, ave.q1(0.6f, -1));
                invalidateSelf();
                canvas.restore();
                pm.Q(canvas, rectF2, M);
                return;
            }
        }
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
