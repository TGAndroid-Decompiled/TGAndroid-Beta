package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
public final class g1c extends wxb {
    public int E;
    public float F;
    public ValueAnimator G;
    public Layout x;
    public float y;

    public final void d(String str, boolean z) {
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        if (z && getHeight() > 0 && getTextView().getLayout() != null && !TextUtils.equals(str, getText())) {
            this.x = getTextView().getLayout();
            this.y = getTextView().getTotalPaddingTop() + getTextView().getTop();
            this.E = getHeight();
            this.F = 0.0f;
            setText(str);
            getTextView().setAlpha(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.G = ofFloat;
            ofFloat.setDuration(420L);
            this.G.setInterpolator(re7.M);
            this.G.addUpdateListener(new wlb(this, (byte) 3));
            this.G.addListener(new eeb(this, (byte) 10));
            this.G.start();
            return;
        }
        this.x = null;
        this.E = -1;
        this.F = 1.0f;
        getTextView().setAlpha(1.0f);
        setText(str);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Layout layout = this.x;
        if (layout != null && this.F < 1.0f) {
            TextPaint paint = layout.getPaint();
            int alpha = paint.getAlpha();
            paint.setAlpha((int) ((1.0f - this.F) * alpha));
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
        if (this.E >= 0) {
            setMeasuredDimension(getMeasuredWidth(), Math.round(bm.Y1(this.F, this.E, getMeasuredHeight())));
        }
    }
}
