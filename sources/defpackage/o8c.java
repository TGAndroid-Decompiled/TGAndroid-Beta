package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
public final class o8c extends rpa {
    public final Paint m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public ValueAnimator q0;
    public float r0;
    public final float[] s0;
    public boolean t0;
    public final p8c u0;

    public o8c(p8c p8cVar, Context context) {
        super(context, null);
        this.u0 = p8cVar;
        this.m0 = new Paint(1);
        this.n0 = false;
        this.o0 = false;
        this.p0 = false;
        this.r0 = 0.0f;
        this.s0 = new float[8];
        setWillNotDraw(false);
        int i = p8cVar.u0;
        setPadding(i, 0, i, 0);
        setDelegate(new n8c(this));
    }

    public final float X() {
        p8c p8cVar = this.u0;
        return Math.min(1.0f, Math.max(0.0f, p8cVar.o1 / (p8cVar.l1 * 2.0f)));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        Canvas canvas2;
        int v0;
        int max;
        boolean z3;
        float f;
        float f2;
        p8c p8cVar = this.u0;
        e9c e9cVar = p8cVar.n1;
        int i = p8cVar.l1;
        GradientDrawable gradientDrawable = p8cVar.m1;
        float X = X();
        boolean z4 = false;
        if (X == 0.0f && !p8cVar.J) {
            z = true;
        } else {
            z = false;
        }
        if (this.p0 != z) {
            ValueAnimator valueAnimator = this.q0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.p0 = z;
            ValueAnimator valueAnimator2 = this.q0;
            float f3 = this.r0;
            if (valueAnimator2 == null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
                this.q0 = ofFloat;
                ofFloat.addUpdateListener(new w1c(this, (byte) 5));
                this.q0.setDuration(200L);
            } else {
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                valueAnimator2.setFloatValues(f3, f);
            }
            this.q0.start();
        }
        if (this.r0 > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.t0 != z2) {
            this.t0 = z2;
            if (hm.B(brb.v0(brb.h5, p8cVar.J0)) > 0.721f) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (hm.B(brb.v(brb.v0(brb.s8, p8cVar.J0), 855638016)) > 0.721f) {
                z4 = true;
            }
            if (!z2) {
                z3 = z4;
            }
            hm.n3(p8cVar.getWindow(), z3);
        }
        if (this.r0 > 0.0f) {
            int v02 = brb.v0(brb.h5, p8cVar.J0);
            Paint paint = this.m0;
            paint.setColor(v02);
            float max2 = (int) Math.max(0.0f, e9cVar.getTranslationY() + (hm.m - i) + ((1.0f - X()) * i) + p8cVar.o1 + hm.L(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(p8cVar.u0, hm.U1(this.r0, max, -hm.m), getMeasuredWidth() - p8cVar.u0, max2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (e9cVar.getTranslationY() + hm.m) - i);
        int L = hm.L(36.0f);
        int L2 = hm.L(4.0f);
        int i2 = (int) ((1.0f - X) * L2 * 2.0f);
        gradientDrawable.setCornerRadius(hm.L(2.0f));
        gradientDrawable.setColor(co2.p(brb.v0(brb.zj, p8cVar.J0), (int) (Color.alpha(v0) * X)));
        gradientDrawable.setBounds((getWidth() - L) / 2, mk9.w(10.0f, p8cVar.o1, i2), (getWidth() + L) / 2, hm.L(10.0f) + p8cVar.o1 + i2 + L2);
        gradientDrawable.draw(canvas2);
        canvas2.restore();
    }

    @Override
    public final float getTranslationY() {
        return this.u0.n1.getTranslationY();
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        hm.d3(new l0c(this, (byte) 8), 200L);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        p8c p8cVar = this.u0;
        GradientDrawable gradientDrawable = p8cVar.m1;
        e9c e9cVar = p8cVar.n1;
        if (e9cVar.c()) {
            p8cVar.o1 = e9cVar.getContentTopOffset();
            p8cVar.b.invalidate();
        }
        super.onDraw(canvas);
        float X = X();
        int i2 = p8cVar.l1;
        int i3 = (int) ((1.0f - X) * i2);
        int i4 = hm.m - i2;
        canvas.save();
        canvas.translate(0.0f, e9cVar.getTranslationY() + i4);
        Drawable drawable = p8cVar.s0;
        int i5 = (p8cVar.o1 - p8cVar.t0) + i3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (i4 < 0) {
            i = -i4;
        } else {
            i = 0;
        }
        drawable.setBounds(0, i5, measuredWidth, measuredHeight + i);
        p8cVar.s0.draw(canvas);
        if (X > 0.0f && X < 1.0f) {
            float L = hm.L(12.0f) * X;
            gradientDrawable.setColor(brb.v0(brb.h5, p8cVar.J0));
            float[] fArr = this.s0;
            fArr[3] = L;
            fArr[2] = L;
            fArr[1] = L;
            fArr[0] = L;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(p8cVar.u0, p8cVar.o1 + i3, getWidth() - p8cVar.u0, hm.L(24.0f) + p8cVar.o1 + i3);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            p8c p8cVar = this.u0;
            if (p8cVar.o1 != 0 && motionEvent.getY() < p8cVar.o1) {
                p8cVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = hm.m;
        int Q = Q();
        int size = (int) (((View.MeasureSpec.getSize(getMeasuredHeight()) - i5) + Q) * 0.2f);
        this.o0 = true;
        int L = hm.L(20.0f);
        p8c p8cVar = this.u0;
        e9c e9cVar = p8cVar.n1;
        if (Q > L) {
            e9cVar.a(true);
            p8cVar.r0 = false;
            this.n0 = true;
        } else {
            e9cVar.a(false);
            p8cVar.r0 = true;
            this.n0 = false;
        }
        e9cVar.setContentViewPaddingTop(size);
        if (getPaddingTop() != i5) {
            int i6 = p8cVar.u0;
            setPadding(i6, i5, i6, 0);
        }
        this.o0 = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.u0.J && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (!this.o0) {
            super.requestLayout();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        this.u0.n1.setTranslationY(f);
        invalidate();
    }
}
