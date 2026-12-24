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
import org.telegram.tgnet.tl.TL_wallet;
public final class agd extends w85 {
    public TL_wallet.nftItem B0;
    public mgd C0;
    public float D0;
    public boolean E0;
    public ValueAnimator F0;

    @Override
    public final void b(c76 c76Var, Canvas canvas, float f, float f2, float f3) {
        if (this.D0 == 1.0f) {
            super.b(c76Var, canvas, f, f2, f3);
            return;
        }
        canvas.save();
        float f4 = this.D0;
        canvas.scale(f4, f4, f / 2.0f, f2 / 2.0f);
        super.b(c76Var, canvas, f, f2, f3);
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
        mgd mgdVar;
        float f;
        float l;
        float f2;
        int i;
        float f3;
        float f4;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout && (mgdVar = this.C0) != null) {
            RectF rectF = mgdVar.L;
            Paint paint = mgdVar.y;
            lgd lgdVar = mgdVar.o1;
            if (this == mgdVar.p1 && lgdVar != null && lgdVar.v != null) {
                paint.setShader(null);
                paint.setColorFilter(null);
                float l2 = Utilities.l(mgdVar.t1.a);
                float[] E = mgdVar.E(mgdVar.r1 % 2.0f);
                float f5 = E[0] * l2;
                float f6 = E[1] * l2;
                float f7 = E[2] * l2;
                int left = frameLayout.getLeft();
                yg0 yg0Var = this.H;
                float left2 = yg0Var.getLeft() + left + (yg0Var.getWidth() / 2.0f);
                float height = (yg0Var.getHeight() / 2.0f) + yg0Var.getTop() + frameLayout.getTop();
                float B = xyb.B(f7, 0.025f, (0.07f * f6) + 1.0f, (yg0Var.getWidth() * 288) / 268.0f);
                if (f6 > 0.01f && lgdVar.w != null) {
                    float f8 = ((176.0f * B) / 128.0f) / 2.0f;
                    float M = (cn.M(2.0f) * f6) + height;
                    f = 0.01f;
                    rectF.set(left2 - f8, M - f8, left2 + f8, M + f8);
                    paint.setColor(-16777216);
                    paint.setAlpha((int) (60.0f * f6));
                    canvas.drawBitmap(lgdVar.w, (Rect) null, rectF, paint);
                    paint.setColor(-1);
                } else {
                    f = 0.01f;
                }
                if (lgdVar.u == null) {
                    l = 0.0f;
                } else {
                    l = Utilities.l(1.4f * f6);
                }
                float M2 = height - (cn.M(5.0f) * f6);
                float f9 = f6 * (-5.0f);
                if (l < 0.99f) {
                    paint.setAlpha(255);
                    f3 = M2;
                    f4 = f9;
                    f2 = B;
                    i = 255;
                    mgdVar.r(canvas, lgdVar.v, left2, f3, f2, f5, 1.0f, f4, 0.24f, 0.97f);
                } else {
                    f2 = B;
                    i = 255;
                    f3 = M2;
                    f4 = f9;
                }
                if (l > f) {
                    paint.setAlpha((int) (l * 255.0f));
                    mgdVar.r(canvas, lgdVar.u, left2, f3, f2, f5, 1.0f, f4, 0.24f, 0.97f);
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
        ofFloat.addUpdateListener(new usb(this, (byte) 29));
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
        mgd mgdVar = this.C0;
        if (mgdVar != null) {
            mgdVar.i(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        mgd mgdVar = this.C0;
        if (mgdVar != null) {
            mgdVar.h.remove(this);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        iq2.c0 = getMeasuredHeight();
    }
}
