package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
public final class kp4 extends View {
    public int H;
    public int I;
    public RectF J;
    public float K;
    public ValueAnimator L;
    public boolean a;
    public boolean b;
    public boolean c;
    public String d;
    public TextPaint e;
    public Paint f;
    public Paint h;
    public Paint n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public final void a(boolean z, boolean z2) {
        this.b = z;
        float f = 0.0f;
        if (this.a && z2) {
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.L.cancel();
            }
            float f2 = this.K;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.L = ofFloat;
            ofFloat.addUpdateListener(new od4(this, (byte) 10));
            this.L.setDuration(300L);
            this.L.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.K = f;
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        Canvas canvas2;
        int i = this.x;
        RectF rectF = this.J;
        Paint paint = this.h;
        Paint paint2 = this.n;
        Paint paint3 = this.f;
        TextPaint textPaint = this.e;
        super.draw(canvas);
        float f2 = this.K;
        if (f2 <= 0.5f) {
            f = f2 / 0.5f;
            paint3.setColor(Color.rgb(Color.red(this.r) + ((int) ((Color.red(this.s) - Color.red(this.r)) * f)), Color.green(this.r) + ((int) ((Color.green(this.s) - Color.green(this.r)) * f)), Color.blue(this.r) + ((int) ((Color.blue(this.s) - Color.blue(this.r)) * f))));
            textPaint.setColor(Color.rgb(Color.red(this.s) + ((int) ((Color.red(this.w) - Color.red(this.s)) * f)), Color.green(this.s) + ((int) ((Color.green(this.w) - Color.green(this.s)) * f)), Color.blue(this.s) + ((int) ((Color.blue(this.w) - Color.blue(this.s)) * f))));
        } else {
            textPaint.setColor(this.w);
            paint3.setColor(this.s);
            f = 1.0f;
        }
        int measuredHeight = getMeasuredHeight() >> 1;
        paint.setColor(this.s);
        canvas.drawRoundRect(rectF, i / 2.0f, i / 2.0f, paint3);
        canvas.drawRoundRect(rectF, i / 2.0f, i / 2.0f, paint);
        String str = this.d;
        if (str != null) {
            canvas.drawText(str, (f * this.H) + (getMeasuredWidth() >> 1), (textPaint.getTextSize() * 0.35f) + measuredHeight, textPaint);
        }
        float f3 = 2.0f - (this.K / 0.5f);
        canvas.save();
        canvas.scale(0.9f, 0.9f, nm.O(7.0f), measuredHeight);
        canvas.translate(nm.M(12.0f), measuredHeight - nm.M(9.0f));
        if (this.K > 0.5f) {
            paint2.setColor(this.w);
            float f4 = 1.0f - f3;
            canvas2 = canvas;
            canvas2.drawLine(nm.O(7.0f), (int) nm.O(13.0f), (int) (nm.O(7.0f) - (nm.M(4.0f) * f4)), (int) (nm.O(13.0f) - (nm.M(4.0f) * f4)), paint2);
            canvas2.drawLine((int) nm.O(7.0f), (int) nm.O(13.0f), (int) ((nm.M(8.0f) * f4) + nm.O(7.0f)), (int) (nm.O(13.0f) - (nm.M(8.0f) * f4)), paint2);
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a = true;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int measureText;
        Paint paint = this.h;
        RectF rectF = this.J;
        int i3 = this.I;
        String str = this.d;
        if (str == null) {
            measureText = 0;
        } else {
            measureText = (int) this.e.measureText(str);
        }
        setMeasuredDimension(measureText + (this.y << 1) + (i3 << 1), nm.M(4.0f) + this.x);
        if (getMeasuredWidth() != 0) {
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            rectF.inset((paint.getStrokeWidth() / 2.0f) + i3, (paint.getStrokeWidth() / 2.0f) + i3);
        }
    }

    public void setChecked(boolean z) {
        a(z, true);
    }

    public void setText(String str) {
        this.d = str;
        requestLayout();
    }
}
