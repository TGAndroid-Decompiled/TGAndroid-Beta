package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
public final class ibf extends Drawable {
    public final Paint a;
    public final Paint b;
    private final Path c;
    private final Path d;
    private final Path e;
    public float f;
    public float g;
    public float h;
    public int i;
    public int j;
    public float k;
    public float l;
    public float m;
    public long n;
    public float o;
    public float p;
    public float q;
    public long r;
    public float s;
    public final RectF t;

    public ibf() {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Path();
        this.d = new Path();
        this.e = new Path();
        this.f = Float.NaN;
        this.i = -12566464;
        this.j = -13853712;
        this.o = -45.0f;
        this.p = -45.0f;
        this.q = -45.0f;
        this.t = new RectF();
        mq1.r(paint, Paint.Style.STROKE, 1.66f);
    }

    public final void a(boolean z) {
        float f;
        this.l = this.k;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.m = f;
        this.n = SystemClock.uptimeMillis();
        invalidateSelf();
    }

    public final void b(int i) {
        float f = 180.0f;
        float f2 = ((((((i * 90.0f) - 45.0f) - this.o) % 360.0f) + 540.0f) % 360.0f) - 180.0f;
        if (Math.abs(Math.abs(f2) - 180.0f) >= 1.0f) {
            f = f2;
        }
        float f3 = this.o;
        this.p = f3;
        this.q = f3 + f;
        this.r = SystemClock.uptimeMillis();
        invalidateSelf();
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        float min = Math.min(1.0f, ((float) (uptimeMillis - this.n)) / 220.0f);
        float f = this.l;
        this.k = (h63.h.getInterpolation(min) * (this.m - f)) + f;
        boolean z2 = true;
        if (min < 1.0f) {
            z = true;
        } else {
            z = false;
        }
        float min2 = Math.min(1.0f, ((float) (uptimeMillis - this.r)) / 420.0f);
        float f2 = this.p;
        this.o = (h63.k.getInterpolation(min2) * (this.q - f2)) + f2;
        if (min2 >= 1.0f) {
            z2 = z;
        }
        float exactCenterX = getBounds().exactCenterX();
        float exactCenterY = getBounds().exactCenterY();
        int i = (this.k > 0.0f ? 1 : (this.k == 0.0f ? 0 : -1));
        Paint paint = this.b;
        if (i > 0 && this.s > 0.0f) {
            paint.setColor(this.j);
            paint.setAlpha((int) (this.k * 255.0f));
            canvas.drawCircle(exactCenterX, exactCenterY, this.s, paint);
        }
        int f3 = ro2.f(this.k, this.i, -1);
        float O = nm.O(22.0f) / 72.0f;
        double radians = Math.toRadians(this.o);
        float y = h50.y((float) (Math.cos(radians) * 1.4142135623730951d), 12.5f, O, exactCenterX);
        float y2 = h50.y((float) (Math.sin(radians) * 1.4142135623730951d), 17.5f, O, exactCenterY);
        float f4 = this.o;
        if (f4 != this.f || exactCenterX != this.g || exactCenterY != this.h) {
            this.f = f4;
            this.g = exactCenterX;
            this.h = exactCenterY;
            Paint paint2 = this.a;
            paint2.setStrokeWidth(4.8f * O);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            float f5 = 16.5f * O;
            float f6 = 25.5f * O;
            RectF rectF = this.t;
            rectF.set(exactCenterX - f5, exactCenterY - f6, exactCenterX + f5, exactCenterY + f6);
            this.c.rewind();
            Path path = this.c;
            float f7 = 6.0f * O;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(rectF, f7, f7, direction);
            paint2.getFillPath(this.c, this.e);
            this.d.rewind();
            this.d.addCircle(y, y2, 16.3f * O, direction);
            this.e.op(this.d, Path.Op.DIFFERENCE);
        }
        paint.setColor(f3);
        paint.setAlpha(255);
        canvas.drawPath(this.e, paint);
        canvas.drawCircle(y, y2, O * 11.0f, paint);
        if (z2) {
            invalidateSelf();
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return nm.M(30.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return nm.M(30.0f);
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
