package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
public final class u7c extends m4c {
    public int H;
    public float I;
    public ValueAnimator J;
    public Layout x;
    public float y;

    public final void d(String str, boolean z) {
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.J = null;
        }
        if (z && getHeight() > 0 && getTextView().getLayout() != null && !TextUtils.equals(str, getText())) {
            this.x = getTextView().getLayout();
            this.y = getTextView().getTotalPaddingTop() + getTextView().getTop();
            this.H = getHeight();
            this.I = 0.0f;
            setText(str);
            getTextView().setAlpha(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.J = ofFloat;
            ofFloat.setDuration(420L);
            this.J.setInterpolator(dk7.O);
            this.J.addUpdateListener(new grb(this, (byte) 6));
            this.J.addListener(new rhb(this, (byte) 12));
            this.J.start();
            return;
        }
        this.x = null;
        this.H = -1;
        this.I = 1.0f;
        getTextView().setAlpha(1.0f);
        setText(str);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Layout layout = this.x;
        if (layout != null && this.I < 1.0f) {
            TextPaint paint = layout.getPaint();
            int alpha = paint.getAlpha();
            paint.setAlpha((int) ((1.0f - this.I) * alpha));
            canvas.save();
            canvas.translate(getTextView().getTotalPaddingLeft() + getTextView().getLeft(), this.y);
            this.x.draw(canvas);
            canvas.restore();
            paint.setAlpha(alpha);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.H >= 0) {
            setMeasuredDimension(getMeasuredWidth(), Math.round(cn.Y1(this.I, this.H, getMeasuredHeight())));
        }
    }
}
