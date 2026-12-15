package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class m58 extends z64 {
    public final Paint h;
    public long n;
    public float r;
    public float s;
    public int w;
    public int x;
    public final ykb y;

    public m58(ykb ykbVar, Context context, wl4 wl4Var) {
        super(context, wl4Var);
        this.y = ykbVar;
        Paint paint = new Paint();
        this.h = paint;
        setWillNotDraw(false);
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.y.R1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        Canvas canvas2;
        int measuredWidth;
        float measuredWidth2;
        int measuredHeight;
        float measuredHeight2;
        super.onDraw(canvas);
        long min = Math.min(16L, System.currentTimeMillis() - this.n);
        this.n = System.currentTimeMillis();
        ykb ykbVar = this.y;
        g74 g74Var = ykbVar.k0;
        if (g74Var != null && !g74Var.r && g74Var.n) {
            i = g74Var.getStickyX();
            i2 = ykbVar.k0.getStickyY();
        } else {
            i = 0;
            i2 = 0;
        }
        if (i != 0) {
            this.w = i;
        }
        if (i2 != 0) {
            this.x = i2;
        }
        float f = this.r;
        if (i != 0) {
            if (f != 1.0f) {
                this.r = d37.w((float) min, 150.0f, f, 1.0f);
                invalidate();
            }
        } else if (f != 0.0f) {
            this.r = ds1.w((float) min, 150.0f, f, 0.0f);
            invalidate();
        }
        float f2 = this.s;
        if (i2 != 0) {
            if (f2 != 1.0f) {
                this.s = d37.w((float) min, 150.0f, f2, 1.0f);
                invalidate();
            }
        } else if (f2 != 0.0f) {
            this.s = ds1.w((float) min, 150.0f, f2, 0.0f);
            invalidate();
        }
        float f3 = this.s;
        int i3 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
        Paint paint = this.h;
        if (i3 != 0) {
            paint.setAlpha((int) (f3 * 255.0f));
            int i4 = this.x;
            if (i4 == 1) {
                measuredHeight = bm.M(64.0f);
            } else if (i4 == 2) {
                measuredHeight2 = getMeasuredHeight() / 2.0f;
                float f4 = measuredHeight2;
                canvas2 = canvas;
                canvas2.drawLine(0.0f, f4, getMeasuredWidth(), f4, paint);
            } else {
                measuredHeight = getMeasuredHeight() - bm.M(64.0f);
            }
            measuredHeight2 = measuredHeight;
            float f42 = measuredHeight2;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, f42, getMeasuredWidth(), f42, paint);
        } else {
            canvas2 = canvas;
        }
        float f5 = this.r;
        if (f5 != 0.0f) {
            paint.setAlpha((int) (f5 * 255.0f));
            int i5 = this.w;
            if (i5 == 1) {
                measuredWidth = bm.M(8.0f);
            } else if (i5 == 2) {
                measuredWidth2 = getMeasuredWidth() / 2.0f;
                float f6 = measuredWidth2;
                canvas2.drawLine(f6, 0.0f, f6, getMeasuredHeight(), paint);
            } else {
                measuredWidth = getMeasuredWidth() - bm.M(8.0f);
            }
            measuredWidth2 = measuredWidth;
            float f62 = measuredWidth2;
            canvas2.drawLine(f62, 0.0f, f62, getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ykb ykbVar = this.y;
        m58 m58Var = ykbVar.s0;
        if (ykbVar.s1 <= 0) {
            ykbVar.s1 = m58Var.getMeasuredWidth();
        }
        if (ykbVar.t1 <= 0) {
            ykbVar.t1 = m58Var.getMeasuredHeight();
        }
        ykbVar.B0();
    }
}
