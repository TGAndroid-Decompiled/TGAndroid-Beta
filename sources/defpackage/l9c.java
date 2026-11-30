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
public final class l9c extends rqa {
    public final Paint m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public ValueAnimator q0;
    public float r0;
    public final float[] s0;
    public boolean t0;
    public final m9c u0;

    public l9c(m9c m9cVar, Context context) {
        super(context, null);
        this.u0 = m9cVar;
        this.m0 = new Paint(1);
        this.n0 = false;
        this.o0 = false;
        this.p0 = false;
        this.r0 = 0.0f;
        this.s0 = new float[8];
        setWillNotDraw(false);
        int i = m9cVar.u0;
        setPadding(i, 0, i, 0);
        setDelegate(new k9c(this));
    }

    public final float X() {
        m9c m9cVar = this.u0;
        return Math.min(1.0f, Math.max(0.0f, m9cVar.o1 / (m9cVar.l1 * 2.0f)));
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
        m9c m9cVar = this.u0;
        aac aacVar = m9cVar.n1;
        int i = m9cVar.l1;
        GradientDrawable gradientDrawable = m9cVar.m1;
        float X = X();
        boolean z4 = false;
        if (X == 0.0f && !m9cVar.J) {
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
                ofFloat.addUpdateListener(new o3c(this, (byte) 3));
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
            if (hl.B(xrb.v0(xrb.h5, m9cVar.J0)) > 0.721f) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (hl.B(xrb.v(xrb.v0(xrb.s8, m9cVar.J0), 855638016)) > 0.721f) {
                z4 = true;
            }
            if (!z2) {
                z3 = z4;
            }
            hl.o3(m9cVar.getWindow(), z3);
        }
        if (this.r0 > 0.0f) {
            int v02 = xrb.v0(xrb.h5, m9cVar.J0);
            Paint paint = this.m0;
            paint.setColor(v02);
            float max2 = (int) Math.max(0.0f, aacVar.getTranslationY() + (hl.m - i) + ((1.0f - X()) * i) + m9cVar.o1 + hl.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(m9cVar.u0, hl.V1(this.r0, max, -hl.m), getMeasuredWidth() - m9cVar.u0, max2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (aacVar.getTranslationY() + hl.m) - i);
        int M = hl.M(36.0f);
        int M2 = hl.M(4.0f);
        int i2 = (int) ((1.0f - X) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(hl.M(2.0f));
        gradientDrawable.setColor(fn2.o(xrb.v0(xrb.zj, m9cVar.J0), (int) (Color.alpha(v0) * X)));
        gradientDrawable.setBounds((getWidth() - M) / 2, jl9.v(10.0f, m9cVar.o1, i2), (getWidth() + M) / 2, hl.M(10.0f) + m9cVar.o1 + i2 + M2);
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
        hl.e3(new y1c(this, (byte) 8), 200L);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        m9c m9cVar = this.u0;
        GradientDrawable gradientDrawable = m9cVar.m1;
        aac aacVar = m9cVar.n1;
        if (aacVar.c()) {
            m9cVar.o1 = aacVar.getContentTopOffset();
            m9cVar.b.invalidate();
        }
        super.onDraw(canvas);
        float X = X();
        int i2 = m9cVar.l1;
        int i3 = (int) ((1.0f - X) * i2);
        int i4 = hl.m - i2;
        canvas.save();
        canvas.translate(0.0f, aacVar.getTranslationY() + i4);
        Drawable drawable = m9cVar.s0;
        int i5 = (m9cVar.o1 - m9cVar.t0) + i3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (i4 < 0) {
            i = -i4;
        } else {
            i = 0;
        }
        drawable.setBounds(0, i5, measuredWidth, measuredHeight + i);
        m9cVar.s0.draw(canvas);
        if (X > 0.0f && X < 1.0f) {
            float M = hl.M(12.0f) * X;
            gradientDrawable.setColor(xrb.v0(xrb.h5, m9cVar.J0));
            float[] fArr = this.s0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(m9cVar.u0, m9cVar.o1 + i3, getWidth() - m9cVar.u0, hl.M(24.0f) + m9cVar.o1 + i3);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            m9c m9cVar = this.u0;
            if (m9cVar.o1 != 0 && motionEvent.getY() < m9cVar.o1) {
                m9cVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = hl.m;
        int Q = Q();
        int size = (int) (((View.MeasureSpec.getSize(getMeasuredHeight()) - i5) + Q) * 0.2f);
        this.o0 = true;
        int M = hl.M(20.0f);
        m9c m9cVar = this.u0;
        aac aacVar = m9cVar.n1;
        if (Q > M) {
            aacVar.a(true);
            m9cVar.r0 = false;
            this.n0 = true;
        } else {
            aacVar.a(false);
            m9cVar.r0 = true;
            this.n0 = false;
        }
        aacVar.setContentViewPaddingTop(size);
        if (getPaddingTop() != i5) {
            int i6 = m9cVar.u0;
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
