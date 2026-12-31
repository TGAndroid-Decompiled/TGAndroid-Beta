package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class ms9 extends FrameLayout {
    public float H;
    public final Paint a;
    public final lc5 b;
    public final RectF c;
    public float d;
    public float e;
    public float f;
    public final Paint h;
    public float n;
    public boolean r;
    public float[] s;
    private final Path w;
    public final PathMeasure x;
    private final Path y;

    public ms9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        lc5 lc5Var = new lc5(this, (byte) 2);
        this.b = lc5Var;
        this.c = new RectF();
        this.f = 1.0f;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.w = new Path();
        this.x = new PathMeasure();
        this.y = new Path();
        this.H = 1.0f;
        a(paint, 0.2f);
        a(lc5Var, 1.0f);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(pm.O(1.5f) + pm.M(4.0f));
        setWillNotDraw(false);
    }

    public static void a(Paint paint, float f) {
        paint.setColor(-1);
        paint.setAlpha(Math.round(f * 255.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void b(Canvas canvas) {
        int round;
        float f;
        float f2;
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float min = (Math.min(getWidth(), getHeight()) / 2.0f) - this.e;
        float M = pm.M(20.0f) + min + pm.M(2.0f);
        float degrees = (float) Math.toDegrees(pm.M(120.0f) / M);
        float max = Math.max(0.0f, Math.min(1.0f, this.f)) * degrees;
        if (max > 0.01f) {
            float[] fArr = this.s;
            lc5 lc5Var = this.b;
            Paint paint = this.a;
            Paint paint2 = this.h;
            if (fArr != null) {
                float M2 = pm.M(2.0f) + pm.M(20.0f);
                float f3 = degrees / 2.0f;
                float f4 = f3 + 90.0f;
                float f5 = 90.0f - f3;
                this.w.rewind();
                int i = 0;
                while (i <= 48) {
                    float f6 = width;
                    float e = zo6.e(f5 - f4, i, 48.0f, f4);
                    float f7 = height;
                    float f8 = min;
                    double radians = Math.toRadians(e);
                    int length = fArr.length;
                    float f9 = length * ((((e % 360.0f) + 360.0f) % 360.0f) / 360.0f);
                    int i2 = (int) f9;
                    int i3 = i2 % length;
                    int i4 = (i3 + 1) % length;
                    float f10 = fArr[i3];
                    float f11 = ((((fArr[i4] - f10) * (f9 - i2)) + f10) * f8) + M2;
                    float cos = (((float) Math.cos(radians)) * f11) + f6;
                    float sin = (((float) Math.sin(radians)) * f11) + f7;
                    Path path = this.w;
                    if (i == 0) {
                        path.moveTo(cos, sin);
                    } else {
                        path.lineTo(cos, sin);
                    }
                    i++;
                    height = f7;
                    min = f8;
                    width = f6;
                }
                Path path2 = this.w;
                PathMeasure pathMeasure = this.x;
                int i5 = 0;
                pathMeasure.setPath(path2, false);
                float length2 = pathMeasure.getLength();
                float f12 = (max * 0.5f) / degrees;
                float f13 = 0.5f - f12;
                float f14 = f12 + 0.5f;
                int alpha = lc5Var.getAlpha();
                this.y.rewind();
                float f15 = length2 * f13;
                pathMeasure.getSegment(f15, length2 * f14, this.y, true);
                paint2.setColor(-16777216);
                if (!this.r) {
                    i5 = Math.round(alpha * 0.06f);
                }
                paint2.setAlpha(i5);
                canvas.drawPath(this.y, paint2);
                float f16 = alpha;
                if (this.r) {
                    f2 = 0.3f;
                } else {
                    f2 = 0.25f;
                }
                paint.setAlpha(Math.round((f2 - (this.n * 0.1f)) * f16));
                canvas.drawPath(this.y, paint);
                float min2 = Math.min(f14, Math.max(f13, this.d));
                if (min2 > f13) {
                    this.y.rewind();
                    pathMeasure.getSegment(f15, length2 * min2, this.y, true);
                    canvas.drawPath(this.y, lc5Var);
                    return;
                }
                return;
            }
            RectF rectF = this.c;
            rectF.set(width - M, height - M, width + M, height + M);
            int alpha2 = lc5Var.getAlpha();
            paint2.setColor(-16777216);
            if (this.r) {
                round = 0;
            } else {
                round = Math.round(alpha2 * 0.06f);
            }
            paint2.setAlpha(round);
            float f17 = max / 2.0f;
            float f18 = f17 + 90.0f;
            float f19 = -max;
            canvas.drawArc(rectF, f18, f19, false, paint2);
            float f20 = alpha2;
            if (this.r) {
                f = 0.3f;
            } else {
                f = 0.25f;
            }
            paint.setAlpha(Math.round((f - (this.n * 0.1f)) * f20));
            canvas.drawArc(rectF, f18, f19, false, paint);
            float f21 = this.d * degrees;
            float f22 = (degrees / 2.0f) + 90.0f;
            float min3 = Math.min(f18, f22);
            float max2 = min3 - Math.max(90.0f - f17, f22 - f21);
            if (max2 > 0.01f) {
                canvas.drawArc(rectF, min3, -max2, false, lc5Var);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float f = this.H;
        if (f <= 0.004f) {
            return;
        }
        if (f < 1.0f) {
            int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, getHeight() / 2.0f, getWidth(), getHeight(), Math.round(this.H * 255.0f));
            b(canvas);
            canvas.restoreToCount(saveLayerAlpha);
            return;
        }
        b(canvas);
    }

    public Paint getPaint() {
        return this.b;
    }

    public void setArcFade(float f) {
        if (this.H == f) {
            return;
        }
        this.H = f;
        invalidate();
    }

    public void setArcInset(float f) {
        this.e = f;
        invalidate();
    }

    public void setArcReveal(float f) {
        if (this.f == f) {
            return;
        }
        this.f = f;
        invalidate();
    }

    public void setDayTheme(boolean z) {
        if (this.r == z) {
            return;
        }
        this.r = z;
        invalidate();
    }

    public void setFlashK(float f) {
        if (this.n == f) {
            return;
        }
        this.n = f;
        int f2 = en2.f(f, -1, -16777216);
        lc5 lc5Var = this.b;
        lc5Var.setColor(Color.argb(lc5Var.getAlpha(), Color.red(f2), Color.green(f2), Color.blue(f2)));
        Paint paint = this.a;
        paint.setColor(Color.argb(paint.getAlpha(), Color.red(f2), Color.green(f2), Color.blue(f2)));
        invalidate();
    }

    public void setProgress(float f) {
        float max = Math.max(0.0f, Math.min(1.0f, f));
        if (this.d == max) {
            return;
        }
        this.d = max;
        invalidate();
    }

    public void setShapeRadii(float[] fArr) {
        this.s = fArr;
        invalidate();
    }
}
