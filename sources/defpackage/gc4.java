package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
public final class gc4 extends TextView {
    public String a;
    public boolean b;
    public float c;
    public ValueAnimator d;
    public final TextPaint e;
    public final Paint f;
    public final RectF h;
    public Drawable n;

    public gc4(Context context) {
        super(context);
        this.e = new TextPaint(1);
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new RectF();
        paint.setColor(Integer.MIN_VALUE);
    }

    public final void a(gc4 gc4Var) {
        boolean z;
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = null;
        String str = gc4Var.a;
        if (str != null && !TextUtils.equals(this.a, str)) {
            z = true;
        } else {
            z = false;
        }
        this.a = gc4Var.a;
        this.b = gc4Var.b;
        this.c = gc4Var.c;
        if (z) {
            super.requestLayout();
        }
        invalidate();
    }

    public final float b(String str) {
        if (str == null) {
            return 0.0f;
        }
        TextPaint paint = getPaint();
        TextPaint textPaint = this.e;
        textPaint.set(paint);
        textPaint.setColor(getCurrentTextColor());
        return textPaint.measureText(str) + am.M(24.0f);
    }

    public final void c(boolean z, boolean z2) {
        float f;
        if (this.b == z && (z2 || this.d == null)) {
            return;
        }
        this.b = z;
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = null;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z2 && this.a != null && isAttachedToWindow()) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c, f);
            this.d = ofFloat;
            ofFloat.addUpdateListener(new h02(this, (byte) 29));
            this.d.setDuration(220L);
            this.d.setInterpolator(r63.f);
            this.d.start();
            return;
        }
        this.c = f;
        invalidate();
    }

    public final void d(String str) {
        boolean z;
        if (!TextUtils.equals(this.a, str)) {
            if (this.a != null && b(str) <= getMeasuredWidth()) {
                z = false;
            } else {
                z = true;
            }
            this.a = str;
            if (z) {
                super.requestLayout();
            } else {
                invalidate();
            }
        }
        c(true, true);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        TextPaint paint = getPaint();
        TextPaint textPaint = this.e;
        textPaint.set(paint);
        textPaint.setColor(getCurrentTextColor());
        if (this.a == null) {
            f = 0.0f;
        } else {
            f = this.c;
        }
        textPaint.set(getPaint());
        textPaint.setColor(getCurrentTextColor());
        float U1 = am.U1(textPaint.measureText(getText().toString()) + am.M(8.0f), b(this.a), f);
        float height = getHeight();
        RectF rectF = this.h;
        rectF.set(getWidth() - U1, 0.0f, getWidth(), height);
        canvas.drawRoundRect(rectF, am.M(4.0f), am.M(4.0f), this.f);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float f2 = height / 2.0f;
        float A = ku2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, f2);
        float centerX = rectF.centerX();
        int alpha = textPaint.getAlpha();
        if (f < 1.0f) {
            String charSequence = getText().toString();
            textPaint.setAlpha((int) ((1.0f - f) * alpha));
            canvas.drawText(charSequence, centerX - (textPaint.measureText(charSequence) / 2.0f), A, textPaint);
        }
        if (f > 0.0f) {
            if (this.n == null) {
                this.n = getContext().getResources().getDrawable(2131232831).mutate();
            }
            float measureText = centerX - ((textPaint.measureText(this.a) + am.M(16.0f)) / 2.0f);
            int i = (int) measureText;
            this.n.setBounds(i, (int) (f2 - am.M(7.0f)), am.M(14.0f) + i, (int) (f2 + am.M(7.0f)));
            this.n.setAlpha((int) (255.0f * f));
            this.n.draw(canvas);
            textPaint.setAlpha((int) (alpha * f));
            canvas.drawText(this.a, measureText + am.M(16.0f), A, textPaint);
        }
        textPaint.setAlpha(alpha);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        TextPaint paint = getPaint();
        TextPaint textPaint = this.e;
        textPaint.set(paint);
        textPaint.setColor(getCurrentTextColor());
        int ceil = (int) Math.ceil(Math.max(textPaint.measureText(getText().toString()) + am.M(8.0f), b(this.a)));
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            M = View.MeasureSpec.getSize(i2);
        } else {
            M = am.M(16.0f);
        }
        setMeasuredDimension(ceil, M);
    }
}
