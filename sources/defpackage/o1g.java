package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class o1g extends x15 {
    public wud B0;
    public y1g C0;
    public float D0;
    public boolean E0;
    public ValueAnimator F0;

    @Override
    public final void b(sx5 sx5Var, Canvas canvas, float f, float f2, float f3) {
        if (this.D0 == 1.0f) {
            super.b(sx5Var, canvas, f, f2, f3);
            return;
        }
        canvas.save();
        float f4 = this.D0;
        canvas.scale(f4, f4, f / 2.0f, f2 / 2.0f);
        super.b(sx5Var, canvas, f, f2, f3);
        canvas.restore();
    }

    @Override
    public final void draw(Canvas canvas) {
        if (this.D0 == 1.0f) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        float f = this.D0;
        canvas.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        y1g y1gVar;
        float f;
        float l;
        float f2;
        int i;
        float f3;
        float f4;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout && (y1gVar = this.C0) != null) {
            RectF rectF = y1gVar.L;
            Paint paint = y1gVar.y;
            x1g x1gVar = y1gVar.o1;
            if (this == y1gVar.p1 && x1gVar != null && x1gVar.v != null) {
                paint.setShader(null);
                paint.setColorFilter(null);
                float l2 = Utilities.l(y1gVar.t1.a);
                float[] E = y1gVar.E(y1gVar.r1 % 2.0f);
                float f5 = E[0] * l2;
                float f6 = E[1] * l2;
                float f7 = E[2] * l2;
                int left = frameLayout.getLeft();
                wf0 wf0Var = this.H;
                float left2 = wf0Var.getLeft() + left + (wf0Var.getWidth() / 2.0f);
                float height = (wf0Var.getHeight() / 2.0f) + wf0Var.getTop() + frameLayout.getTop();
                float B = loa.B(f7, 0.025f, (0.07f * f6) + 1.0f, (wf0Var.getWidth() * 288) / 268.0f);
                if (f6 > 0.01f && x1gVar.w != null) {
                    float f8 = ((176.0f * B) / 128.0f) / 2.0f;
                    float M = (pm.M(2.0f) * f6) + height;
                    f = 0.01f;
                    rectF.set(left2 - f8, M - f8, left2 + f8, M + f8);
                    paint.setColor(-16777216);
                    paint.setAlpha((int) (60.0f * f6));
                    canvas.drawBitmap(x1gVar.w, (Rect) null, rectF, paint);
                    paint.setColor(-1);
                } else {
                    f = 0.01f;
                }
                if (x1gVar.u == null) {
                    l = 0.0f;
                } else {
                    l = Utilities.l(1.4f * f6);
                }
                float M2 = height - (pm.M(5.0f) * f6);
                float f9 = f6 * (-5.0f);
                if (l < 0.99f) {
                    paint.setAlpha(255);
                    f3 = M2;
                    f4 = f9;
                    f2 = B;
                    i = 255;
                    y1gVar.r(canvas, x1gVar.v, left2, f3, f2, f5, 1.0f, f4, 0.24f, 0.97f);
                } else {
                    f2 = B;
                    i = 255;
                    f3 = M2;
                    f4 = f9;
                }
                if (l > f) {
                    paint.setAlpha((int) (l * 255.0f));
                    y1gVar.r(canvas, x1gVar.u, left2, f3, f2, f5, 1.0f, f4, 0.24f, 0.97f);
                }
                paint.setAlpha(i);
            }
        }
        return drawChild;
    }

    @Override
    public final void drawableStateChanged() {
        OvershootInterpolator overshootInterpolator;
        float f;
        long j;
        super.drawableStateChanged();
        if (isPressed() == this.E0) {
            return;
        }
        boolean isPressed = isPressed();
        this.E0 = isPressed;
        if (isPressed) {
            f = 0.96f;
            j = 80;
            overshootInterpolator = null;
        } else {
            overshootInterpolator = new OvershootInterpolator(1.5f);
            f = 1.0f;
            j = 350;
        }
        m(f, j, overshootInterpolator);
    }

    public final void m(float f, long j, OvershootInterpolator overshootInterpolator) {
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.D0, f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new m1g(this, (byte) 0));
        if (overshootInterpolator != null) {
            this.F0.setInterpolator(overshootInterpolator);
        }
        this.F0.setDuration(j);
        this.F0.start();
    }

    public final void n(float f) {
        this.D0 = f;
        invalidate();
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final void o() {
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.D0 == 1.0f) {
            return;
        }
        setScaleX(getScaleX() * this.D0);
        setScaleY(getScaleY() * this.D0);
        n(1.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        y1g y1gVar = this.C0;
        if (y1gVar != null) {
            y1gVar.i(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        y1g y1gVar = this.C0;
        if (y1gVar != null) {
            y1gVar.h.remove(this);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        yl2.c0 = getMeasuredHeight();
    }
}
