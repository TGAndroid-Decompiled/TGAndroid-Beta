package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public abstract class ia8 extends bn9 {
    public static final Paint o3;
    public static final Paint p3;
    private static Path q3;
    public static final Paint r3;
    public final Paint j3;
    public final Paint k3;
    public int l3;
    public jm8 m3;
    public lx2 n3;

    static {
        Paint paint = new Paint(1);
        o3 = paint;
        Paint paint2 = new Paint(1);
        p3 = paint2;
        paint.setColor(-2013265920);
        paint2.setColor(-1996488705);
        q3 = new Path();
        r3 = new Paint(1);
    }

    public ia8(Context context) {
        super(context, null);
        this.j3 = new Paint(1);
        Paint paint = new Paint(1);
        this.k3 = paint;
        this.l3 = -1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.M(2.0f));
        setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        setLayoutManager(new tg5(7));
        setAdapter(new ga8(this, context));
        setOverScrollMode(2);
        setOnItemClickListener(new qo4(this, (byte) 15));
    }

    public static void G1(Canvas canvas, RectF rectF, int i) {
        float f = rectF.left;
        while (f <= rectF.right) {
            float f2 = rectF.top;
            while (f2 <= rectF.bottom) {
                float f3 = i;
                float f4 = f + f3;
                float f5 = f2 + f3;
                Paint paint = o3;
                Canvas canvas2 = canvas;
                canvas2.drawRect(f, f2, f4, f5, paint);
                float f6 = i << 1;
                float f7 = f + f6;
                Paint paint2 = p3;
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

    public static void H1(float f, float f2, float f3, int i, Canvas canvas) {
        Paint paint = r3;
        paint.setColor(i);
        if (paint.getAlpha() != 255) {
            RectF rectF = cm.P;
            rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
            paint.setAlpha(255);
            canvas.drawArc(rectF, -45.0f, -180.0f, true, paint);
            q3.rewind();
            q3.moveTo(rectF.centerX(), rectF.centerY());
            q3.lineTo((float) (((rectF.width() / 2.0f) * 6.123233995736766E-17d) + rectF.centerX()), (float) (((rectF.height() / 2.0f) * (-1.0d)) + rectF.centerY()));
            q3.moveTo(rectF.centerX(), rectF.centerY());
            q3.lineTo((float) (((rectF.width() / 2.0f) * (-1.8369701987210297E-16d)) + rectF.centerX()), (float) (((rectF.height() / 2.0f) * (-1.0d)) + rectF.centerY()));
            q3.addArc(rectF, -45.0f, 180.0f);
            canvas.save();
            canvas.clipPath(q3);
            G1(canvas, rectF, cm.M(4.0f));
            canvas.restore();
            paint.setColor(i);
            canvas.drawArc(rectF, -45.0f, 180.0f, true, paint);
            return;
        }
        canvas.drawCircle(f, f2, f3, paint);
    }

    public final void I1(boolean z, float f) {
        float interpolation;
        float f2;
        if (z) {
            interpolation = i83.g.getInterpolation(f);
        } else {
            interpolation = i83.i.getInterpolation(f);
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
        return this.l3;
    }

    public void setColorListener(lx2 lx2Var) {
        this.n3 = lx2Var;
    }

    public void setColorPalette(jm8 jm8Var) {
        this.m3 = jm8Var;
        getAdapter().f();
    }

    public void setSelectedColorIndex(int i) {
        this.l3 = i;
        getAdapter().f();
    }
}
