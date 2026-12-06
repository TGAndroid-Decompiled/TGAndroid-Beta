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
public final class o0d extends q15 {
    public float A0;
    public boolean B0;
    public ValueAnimator C0;
    public TL_wallet.nftItem y0;
    public a1d z0;

    @Override
    public final void b(oy5 oy5Var, Canvas canvas, float f, float f2, float f3) {
        if (this.A0 == 1.0f) {
            super.b(oy5Var, canvas, f, f2, f3);
            return;
        }
        canvas.save();
        float f4 = this.A0;
        canvas.scale(f4, f4, f / 2.0f, f2 / 2.0f);
        super.b(oy5Var, canvas, f, f2, f3);
        canvas.restore();
    }

    @Override
    public final void draw(Canvas canvas) {
        if (this.A0 == 1.0f) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        float f = this.A0;
        canvas.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a1d a1dVar;
        float f;
        float l;
        float f2;
        int i;
        float f3;
        float f4;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout && (a1dVar = this.z0) != null) {
            RectF rectF = a1dVar.I;
            Paint paint = a1dVar.y;
            z0d z0dVar = a1dVar.l1;
            if (this == a1dVar.m1 && z0dVar != null && z0dVar.v != null) {
                paint.setShader(null);
                paint.setColorFilter(null);
                float l2 = Utilities.l(a1dVar.q1.a);
                float[] E = a1dVar.E(a1dVar.o1 % 2.0f);
                float f5 = E[0] * l2;
                float f6 = E[1] * l2;
                float f7 = E[2] * l2;
                int left = frameLayout.getLeft();
                gf0 gf0Var = this.E;
                float left2 = gf0Var.getLeft() + left + (gf0Var.getWidth() / 2.0f);
                float height = (gf0Var.getHeight() / 2.0f) + gf0Var.getTop() + frameLayout.getTop();
                float B = pvb.B(f7, 0.025f, (0.07f * f6) + 1.0f, (gf0Var.getWidth() * 288) / 268.0f);
                if (f6 > 0.01f && z0dVar.w != null) {
                    float f8 = ((176.0f * B) / 128.0f) / 2.0f;
                    float M = (ul.M(2.0f) * f6) + height;
                    f = 0.01f;
                    rectF.set(left2 - f8, M - f8, left2 + f8, M + f8);
                    paint.setColor(-16777216);
                    paint.setAlpha((int) (60.0f * f6));
                    canvas.drawBitmap(z0dVar.w, (Rect) null, rectF, paint);
                    paint.setColor(-1);
                } else {
                    f = 0.01f;
                }
                if (z0dVar.u == null) {
                    l = 0.0f;
                } else {
                    l = Utilities.l(1.4f * f6);
                }
                float M2 = height - (ul.M(5.0f) * f6);
                float f9 = f6 * (-5.0f);
                if (l < 0.99f) {
                    paint.setAlpha(255);
                    f3 = M2;
                    f4 = f9;
                    f2 = B;
                    i = 255;
                    a1dVar.r(canvas, z0dVar.v, left2, f3, f2, f5, 1.0f, f4, 0.24f, 0.97f);
                } else {
                    f2 = B;
                    i = 255;
                    f3 = M2;
                    f4 = f9;
                }
                if (l > f) {
                    paint.setAlpha((int) (l * 255.0f));
                    a1dVar.r(canvas, z0dVar.u, left2, f3, f2, f5, 1.0f, f4, 0.24f, 0.97f);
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
        if (isPressed() == this.B0) {
            return;
        }
        boolean isPressed = isPressed();
        this.B0 = isPressed;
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
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.A0, f);
        this.C0 = ofFloat;
        ofFloat.addUpdateListener(new dxb(this, (byte) 22));
        if (overshootInterpolator != null) {
            this.C0.setInterpolator(overshootInterpolator);
        }
        this.C0.setDuration(j);
        this.C0.start();
    }

    public final void n(float f) {
        this.A0 = f;
        invalidate();
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final void o() {
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.A0 == 1.0f) {
            return;
        }
        setScaleX(getScaleX() * this.A0);
        setScaleY(getScaleY() * this.A0);
        n(1.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a1d a1dVar = this.z0;
        if (a1dVar != null) {
            a1dVar.i(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        a1d a1dVar = this.z0;
        if (a1dVar != null) {
            a1dVar.h.remove(this);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        mn2.W = getMeasuredHeight();
    }
}
