package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public abstract class s58 extends ch9 {
    public static final Paint n3;
    public static final Paint o3;
    private static Path p3;
    public static final Paint q3;
    public final Paint i3;
    public final Paint j3;
    public int k3;
    public fh8 l3;
    public pv2 m3;

    static {
        Paint paint = new Paint(1);
        n3 = paint;
        Paint paint2 = new Paint(1);
        o3 = paint2;
        paint.setColor(-2013265920);
        paint2.setColor(-1996488705);
        p3 = new Path();
        q3 = new Paint(1);
    }

    public s58(Context context) {
        super(context, null);
        this.i3 = new Paint(1);
        Paint paint = new Paint(1);
        this.j3 = paint;
        this.k3 = -1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
        setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        setLayoutManager(new pd5(7));
        setAdapter(new ze2((byte) 1, context, this));
        setOverScrollMode(2);
        setOnItemClickListener(new el4(this, (byte) 16));
    }

    public static void I1(Canvas canvas, RectF rectF, int i) {
        float f = rectF.left;
        while (f <= rectF.right) {
            float f2 = rectF.top;
            while (f2 <= rectF.bottom) {
                float f3 = i;
                float f4 = f + f3;
                float f5 = f2 + f3;
                Paint paint = n3;
                Canvas canvas2 = canvas;
                canvas2.drawRect(f, f2, f4, f5, paint);
                float f6 = i << 1;
                float f7 = f + f6;
                Paint paint2 = o3;
                float f8 = f2;
                canvas2.drawRect(f4, f8, f7, f5, paint2);
                float f9 = f8 + f6;
                canvas2.drawRect(f4, f5, f7, f9, paint);
                canvas2.drawRect(f, f5, f4, f9, paint2);
                canvas = canvas2;
                f2 = f9;
            }
            f += i << 1;
            canvas = canvas;
        }
    }

    public static void J1(float f, float f2, float f3, int i, Canvas canvas) {
        Paint paint = q3;
        paint.setColor(i);
        if (paint.getAlpha() != 255) {
            RectF rectF = nm.P;
            rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
            paint.setAlpha(255);
            canvas.drawArc(rectF, -45.0f, -180.0f, true, paint);
            p3.rewind();
            p3.moveTo(rectF.centerX(), rectF.centerY());
            p3.lineTo((float) (((rectF.width() / 2.0f) * 6.123233995736766E-17d) + rectF.centerX()), (float) (((rectF.height() / 2.0f) * (-1.0d)) + rectF.centerY()));
            p3.moveTo(rectF.centerX(), rectF.centerY());
            p3.lineTo((float) (((rectF.width() / 2.0f) * (-1.8369701987210297E-16d)) + rectF.centerX()), (float) (((rectF.height() / 2.0f) * (-1.0d)) + rectF.centerY()));
            p3.addArc(rectF, -45.0f, 180.0f);
            canvas.save();
            canvas.clipPath(p3);
            I1(canvas, rectF, nm.M(4.0f));
            canvas.restore();
            paint.setColor(i);
            canvas.drawArc(rectF, -45.0f, 180.0f, true, paint);
            return;
        }
        canvas.drawCircle(f, f2, f3, paint);
    }

    public final void K1(boolean z, float f) {
        float interpolation;
        float f2;
        if (z) {
            interpolation = i63.g.getInterpolation(f);
        } else {
            interpolation = i63.i.getInterpolation(f);
        }
        float childCount = 1.0f / (getChildCount() - 1);
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (i == 0) {
                if (interpolation == 1.0f) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                childAt.setAlpha(f2);
            } else {
                float f3 = i * childCount;
                float min = Math.min(interpolation, f3) / f3;
                childAt.setScaleX(min);
                childAt.setScaleY(min);
            }
        }
        invalidate();
    }

    public int getSelectedColorIndex() {
        return this.k3;
    }

    public void setColorListener(pv2 pv2Var) {
        this.m3 = pv2Var;
    }

    public void setColorPalette(fh8 fh8Var) {
        this.l3 = fh8Var;
        getAdapter().f();
    }

    public void setSelectedColorIndex(int i) {
        this.k3 = i;
        getAdapter().f();
    }
}
